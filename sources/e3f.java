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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class e3f extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ k3f d;

    public e3f(k3f k3fVar, InputStream inputStream) {
        this.d = k3fVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = an.z2(null, R.raw.instant);
            boolean z = z31.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(cz6.n("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        k3f k3fVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            e4f e4fVar = k3fVar.b;
            rv6 rv6Var = e4fVar != null ? (rv6) ((HashMap) e4fVar.d).get(str) : null;
            if (rv6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            sv6 sv6Var = (sv6) rv6Var.a.get("content-type");
            String str3 = sv6Var == null ? null : sv6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = rv6Var.a();
                str2 = str3;
            } catch (IOException e) {
                lk4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                e4f e4fVar2 = k3fVar.b;
                rv6 rv6Var2 = e4fVar2 != null ? (rv6) ((ArrayList) e4fVar2.c).get(0) : null;
                if (rv6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = rv6Var2.a();
                } catch (IOException e2) {
                    lk4.g(e2, true);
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
