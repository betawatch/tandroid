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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class r8d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ w8d d;

    public r8d(w8d w8dVar, InputStream inputStream) {
        this.d = w8dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String y2 = bm.y2(null, R.raw.instant);
            boolean z = o21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(jo4.x("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        w8d w8dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            aia aiaVar = w8dVar.b;
            ip6 ip6Var = aiaVar != null ? (ip6) ((HashMap) aiaVar.d).get(str) : null;
            if (ip6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            jp6 jp6Var = (jp6) ip6Var.a.get("content-type");
            String str3 = jp6Var == null ? null : jp6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = ip6Var.a();
                str2 = str3;
            } catch (IOException e) {
                cg4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                aia aiaVar2 = w8dVar.b;
                ip6 ip6Var2 = aiaVar2 != null ? (ip6) ((ArrayList) aiaVar2.c).get(0) : null;
                if (ip6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = ip6Var2.a();
                } catch (IOException e2) {
                    cg4.g(e2, true);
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
