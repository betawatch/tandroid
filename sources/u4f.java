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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class u4f extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ z4f d;

    public u4f(z4f z4fVar, InputStream inputStream) {
        this.d = z4fVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = an.z2(null, R.raw.instant);
            boolean z = a41.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(qz6.n("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        z4f z4fVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            t5f t5fVar = z4fVar.b;
            tv6 tv6Var = t5fVar != null ? (tv6) ((HashMap) t5fVar.d).get(str) : null;
            if (tv6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            uv6 uv6Var = (uv6) tv6Var.a.get("content-type");
            String str3 = uv6Var == null ? null : uv6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = tv6Var.a();
                str2 = str3;
            } catch (IOException e) {
                mk4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                t5f t5fVar2 = z4fVar.b;
                tv6 tv6Var2 = t5fVar2 != null ? (tv6) ((ArrayList) t5fVar2.c).get(0) : null;
                if (tv6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = tv6Var2.a();
                } catch (IOException e2) {
                    mk4.g(e2, true);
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
