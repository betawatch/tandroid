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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class d4d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ i4d d;

    public d4d(i4d i4dVar, InputStream inputStream) {
        this.d = i4dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String w2 = ol.w2(null, R.raw.instant);
            boolean z = d21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(ig4.y("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        i4d i4dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            c5d c5dVar = i4dVar.b;
            nm6 nm6Var = c5dVar != null ? (nm6) ((HashMap) c5dVar.d).get(str) : null;
            if (nm6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            om6 om6Var = (om6) nm6Var.a.get("content-type");
            String str3 = om6Var == null ? null : om6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = nm6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ue4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                c5d c5dVar2 = i4dVar.b;
                nm6 nm6Var2 = c5dVar2 != null ? (nm6) ((ArrayList) c5dVar2.c).get(0) : null;
                if (nm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = nm6Var2.a();
                } catch (IOException e2) {
                    ue4.g(e2, true);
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
