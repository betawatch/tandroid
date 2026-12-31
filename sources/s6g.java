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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s6g extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ x6g d;

    public s6g(x6g x6gVar, InputStream inputStream) {
        this.d = x6gVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = pm.z2(null, R.raw.instant);
            boolean z = n21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(zo6.o("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        x6g x6gVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            sca scaVar = x6gVar.b;
            pm6 pm6Var = scaVar != null ? (pm6) ((HashMap) scaVar.d).get(str) : null;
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
                qe4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                sca scaVar2 = x6gVar.b;
                pm6 pm6Var2 = scaVar2 != null ? (pm6) ((ArrayList) scaVar2.c).get(0) : null;
                if (pm6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = pm6Var2.a();
                } catch (IOException e2) {
                    qe4.g(e2, true);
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
