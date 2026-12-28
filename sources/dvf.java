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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dvf extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ jvf d;

    public dvf(jvf jvfVar, InputStream inputStream) {
        this.d = jvfVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = nm.z2(null, R.raw.instant);
            boolean z = y21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ss6.o("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        jvf jvfVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            fha fhaVar = jvfVar.b;
            lp6 lp6Var = fhaVar != null ? (lp6) ((HashMap) fhaVar.d).get(str) : null;
            if (lp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            mp6 mp6Var = (mp6) lp6Var.a.get("content-type");
            String str3 = mp6Var == null ? null : mp6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = lp6Var.a();
                str2 = str3;
            } catch (IOException e) {
                tg4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                fha fhaVar2 = jvfVar.b;
                lp6 lp6Var2 = fhaVar2 != null ? (lp6) ((ArrayList) fhaVar2.c).get(0) : null;
                if (lp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = lp6Var2.a();
                } catch (IOException e2) {
                    tg4.g(e2, true);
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
