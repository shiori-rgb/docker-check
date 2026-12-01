import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", Main::handleRequest);
        server.start();
        System.out.println("Server started on port 8080");
    }

    private static void handleRequest(HttpExchange exchange) throws IOException {
        String html = "<html>"
                + "<head><title>Docker確認課題</title></head>"
                + "<body>"
                + "<h1>GitHubとDockerの確認課題</h1>"
                + "<p>Javaプログラムから表示しています</p>"
                + "<p>2回目のコミットで追加しました</p>"
                + "<p>3回目のコミットで追加しました</p>"
                + "</body>"
                + "</html>";
        byte[] responseBytes = html.getBytes("UTF-8");

        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, responseBytes.length);

        try (OutputStream outputStream = exchange.getResponseBody()) {
            outputStream.write(responseBytes);
        }
    }
}
