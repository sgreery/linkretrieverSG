import java.net.*;
import java.io.*;

public class HtmlRead {
    public String linkstart;
    public String linkend;
    public String link;


    public static void main(String[] args) {
        HtmlRead app = new HtmlRead();
    }

    public HtmlRead() {
        try {
            System.out.println();
            URL fred = new URL("https://en.wikipedia.org/wiki/Tom_Brady");
            URLConnection urlc = fred.openConnection();
            urlc.setRequestProperty("User-Agent",
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0 Safari/537.36");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(urlc.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                int start = 0;
                while (true) {
                    int hrefIndex = line.indexOf("href=\"", start);
                    if (hrefIndex == -1)
                        break;
                    linkstart = "href=\"";
                    hrefIndex += linkstart.length();
                    int endIndex = line.indexOf("\"", hrefIndex);
                    if (endIndex == -1)
                        break;
                    linkend = "\"";
                    link = line.substring(hrefIndex, endIndex);

                    if (link.startsWith("/wiki/")) {
                        if (link.indexOf(':') == -1 &&
                                link.indexOf('(') == -1 &&
                                !link.endsWith(".jpg") &&
                                !link.endsWith(".jpeg") &&
                                !link.endsWith(".png") &&
                                !link.endsWith(".svg")) {

                            System.out.println("https://en.wikipedia.org".concat(link));
                        }
                    } else if (link.startsWith("http") &&
                            link.indexOf("wikipedia.org") != -1 &&
                            link.indexOf('(') == -1) {
                        System.out.println(link);
                    }

                    start = endIndex + 1;
                }
            }
            reader.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

}
