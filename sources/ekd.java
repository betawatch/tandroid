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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ekd extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ jkd d;

    public ekd(jkd jkdVar, InputStream inputStream) {
        this.d = jkdVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = cn.z2(null, R.raw.instant);
            boolean z = e41.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(jz6.n("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        jkd jkdVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            qqa qqaVar = jkdVar.b;
            xv6 xv6Var = qqaVar != null ? (xv6) ((HashMap) qqaVar.d).get(str) : null;
            if (xv6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            yv6 yv6Var = (yv6) xv6Var.a.get("content-type");
            String str3 = yv6Var == null ? null : yv6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = xv6Var.a();
                str2 = str3;
            } catch (IOException e) {
                rk4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                qqa qqaVar2 = jkdVar.b;
                xv6 xv6Var2 = qqaVar2 != null ? (xv6) ((ArrayList) qqaVar2.c).get(0) : null;
                if (xv6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = xv6Var2.a();
                } catch (IOException e2) {
                    rk4.g(e2, true);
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
