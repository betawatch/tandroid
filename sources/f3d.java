// default package

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class f3d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ k3d d;

    public f3d(k3d k3dVar, InputStream inputStream) {
        this.d = k3dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String w2 = gl.w2(null, R.raw.instant);
            boolean z = r11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(rw6.o("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        k3d k3dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            e4d e4dVar = k3dVar.b;
            tl6 tl6Var = e4dVar != null ? (tl6) ((HashMap) e4dVar.d).get(str) : null;
            if (tl6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ul6 ul6Var = (ul6) tl6Var.a.get("content-type");
            String str3 = ul6Var == null ? null : ul6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = tl6Var.a();
                str2 = str3;
            } catch (IOException e) {
                zd4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                e4d e4dVar2 = k3dVar.b;
                tl6 tl6Var2 = e4dVar2 != null ? (tl6) ((ArrayList) e4dVar2.c).get(0) : null;
                if (tl6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = tl6Var2.a();
                } catch (IOException e2) {
                    zd4.g(e2, true);
                    return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
                }
            } else {
                this.b = true;
                a = this.c;
            }
        }
        return new WebResourceResponse(str2, null, a);
    }
}
