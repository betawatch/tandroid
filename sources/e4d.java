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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class e4d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ j4d d;

    public e4d(j4d j4dVar, InputStream inputStream) {
        this.d = j4dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String x2 = pl.x2(null, R.raw.instant);
            boolean z = e21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(en4.x("<script>\n", x2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        j4d j4dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            d5d d5dVar = j4dVar.b;
            pm6 pm6Var = d5dVar != null ? (pm6) ((HashMap) d5dVar.d).get(str) : null;
            if (pm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            qm6 qm6Var = (qm6) pm6Var.a.get("content-type");
            String str3 = qm6Var == null ? null : qm6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = pm6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ve4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                d5d d5dVar2 = j4dVar.b;
                pm6 pm6Var2 = d5dVar2 != null ? (pm6) ((ArrayList) d5dVar2.c).get(0) : null;
                if (pm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = pm6Var2.a();
                } catch (IOException e2) {
                    ve4.g(e2, true);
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
