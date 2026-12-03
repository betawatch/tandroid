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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            String w2 = ol.w2(null, R.raw.instant);
            boolean z = d21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(jg4.y("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        j4d j4dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            d5d d5dVar = j4dVar.b;
            om6 om6Var = d5dVar != null ? (om6) ((HashMap) d5dVar.d).get(str) : null;
            if (om6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            pm6 pm6Var = (pm6) om6Var.a.get("content-type");
            String str3 = pm6Var == null ? null : pm6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = om6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ve4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                d5d d5dVar2 = j4dVar.b;
                om6 om6Var2 = d5dVar2 != null ? (om6) ((ArrayList) d5dVar2.c).get(0) : null;
                if (om6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = om6Var2.a();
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
