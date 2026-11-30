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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class b2d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ g2d d;

    public b2d(g2d g2dVar, InputStream inputStream) {
        this.d = g2dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String w2 = hl.w2(null, R.raw.instant);
            boolean z = g11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(uv6.o("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        g2d g2dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            a3d a3dVar = g2dVar.b;
            wk6 wk6Var = a3dVar != null ? (wk6) ((HashMap) a3dVar.d).get(str) : null;
            if (wk6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            xk6 xk6Var = (xk6) wk6Var.a.get("content-type");
            String str3 = xk6Var == null ? null : xk6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = wk6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ed4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                a3d a3dVar2 = g2dVar.b;
                wk6 wk6Var2 = a3dVar2 != null ? (wk6) ((ArrayList) a3dVar2.c).get(0) : null;
                if (wk6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = wk6Var2.a();
                } catch (IOException e2) {
                    ed4.g(e2, true);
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
