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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class e3d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ j3d d;

    public e3d(j3d j3dVar, InputStream inputStream) {
        this.d = j3dVar;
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
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(sw6.o("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        j3d j3dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            d4d d4dVar = j3dVar.b;
            ul6 ul6Var = d4dVar != null ? (ul6) ((HashMap) d4dVar.d).get(str) : null;
            if (ul6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            vl6 vl6Var = (vl6) ul6Var.a.get("content-type");
            String str3 = vl6Var == null ? null : vl6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = ul6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ae4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                d4d d4dVar2 = j3dVar.b;
                ul6 ul6Var2 = d4dVar2 != null ? (ul6) ((ArrayList) d4dVar2.c).get(0) : null;
                if (ul6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = ul6Var2.a();
                } catch (IOException e2) {
                    ae4.g(e2, true);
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
