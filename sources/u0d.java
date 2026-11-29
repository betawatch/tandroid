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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class u0d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ z0d d;

    public u0d(z0d z0dVar, InputStream inputStream) {
        this.d = z0dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String v2 = hm.v2(null, R.raw.instant);
            boolean z = f21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(te4.y("<script>\n", v2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        z0d z0dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            t1d t1dVar = z0dVar.b;
            nk6 nk6Var = t1dVar != null ? (nk6) ((HashMap) t1dVar.d).get(str) : null;
            if (nk6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            ok6 ok6Var = (ok6) nk6Var.a.get("content-type");
            String str3 = ok6Var == null ? null : ok6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = nk6Var.a();
                str2 = str3;
            } catch (IOException e) {
                fd4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                t1d t1dVar2 = z0dVar.b;
                nk6 nk6Var2 = t1dVar2 != null ? (nk6) ((ArrayList) t1dVar2.c).get(0) : null;
                if (nk6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = nk6Var2.a();
                } catch (IOException e2) {
                    fd4.g(e2, true);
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
