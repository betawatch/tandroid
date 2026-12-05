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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class t5d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ y5d d;

    public t5d(y5d y5dVar, InputStream inputStream) {
        this.d = y5dVar;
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
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(wx6.o("<script>\n", x2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        y5d y5dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            s6d s6dVar = y5dVar.b;
            zm6 zm6Var = s6dVar != null ? (zm6) ((HashMap) s6dVar.d).get(str) : null;
            if (zm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            an6 an6Var = (an6) zm6Var.a.get("content-type");
            String str3 = an6Var == null ? null : an6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = zm6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ef4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                s6d s6dVar2 = y5dVar.b;
                zm6 zm6Var2 = s6dVar2 != null ? (zm6) ((ArrayList) s6dVar2.c).get(0) : null;
                if (zm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = zm6Var2.a();
                } catch (IOException e2) {
                    ef4.g(e2, true);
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
