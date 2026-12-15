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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class f8d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ l8d d;

    public f8d(l8d l8dVar, InputStream inputStream) {
        this.d = l8dVar;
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
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(go4.x("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        l8d l8dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            wha whaVar = l8dVar.b;
            fp6 fp6Var = whaVar != null ? (fp6) ((HashMap) whaVar.d).get(str) : null;
            if (fp6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            gp6 gp6Var = (gp6) fp6Var.a.get("content-type");
            String str3 = gp6Var == null ? null : gp6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = fp6Var.a();
                str2 = str3;
            } catch (IOException e) {
                zf4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                wha whaVar2 = l8dVar.b;
                fp6 fp6Var2 = whaVar2 != null ? (fp6) ((ArrayList) whaVar2.c).get(0) : null;
                if (fp6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = fp6Var2.a();
                } catch (IOException e2) {
                    zf4.g(e2, true);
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
