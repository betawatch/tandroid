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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class j0d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ o0d d;

    public j0d(o0d o0dVar, InputStream inputStream) {
        this.d = o0dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String w2 = gl.w2(null, R.raw.instant);
            boolean z = g11.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(me4.y("<script>\n", w2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        o0d o0dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            i1d i1dVar = o0dVar.b;
            sj6 sj6Var = i1dVar != null ? (sj6) ((HashMap) i1dVar.d).get(str) : null;
            if (sj6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            tj6 tj6Var = (tj6) sj6Var.a.get("content-type");
            String str3 = tj6Var == null ? null : tj6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = sj6Var.a();
                str2 = str3;
            } catch (IOException e) {
                yc4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                i1d i1dVar2 = o0dVar.b;
                sj6 sj6Var2 = i1dVar2 != null ? (sj6) ((ArrayList) i1dVar2.c).get(0) : null;
                if (sj6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = sj6Var2.a();
                } catch (IOException e2) {
                    yc4.g(e2, true);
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
