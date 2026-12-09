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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t6d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ z6d d;

    public t6d(z6d z6dVar, InputStream inputStream) {
        this.d = z6dVar;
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
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(bh4.y("<script>\n", y2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        z6d z6dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            uga ugaVar = z6dVar.b;
            ko6 ko6Var = ugaVar != null ? (ko6) ((HashMap) ugaVar.d).get(str) : null;
            if (ko6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            lo6 lo6Var = (lo6) ko6Var.a.get("content-type");
            String str3 = lo6Var == null ? null : lo6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = ko6Var.a();
                str2 = str3;
            } catch (IOException e) {
                mf4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                uga ugaVar2 = z6dVar.b;
                ko6 ko6Var2 = ugaVar2 != null ? (ko6) ((ArrayList) ugaVar2.c).get(0) : null;
                if (ko6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = ko6Var2.a();
                } catch (IOException e2) {
                    mf4.g(e2, true);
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
