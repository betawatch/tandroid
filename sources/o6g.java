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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o6g extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ t6g d;

    public o6g(t6g t6gVar, InputStream inputStream) {
        this.d = t6gVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = pm.z2(null, R.raw.instant);
            boolean z = i21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(tm6.p("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        t6g t6gVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            m7g m7gVar = t6gVar.b;
            lk6 lk6Var = m7gVar != null ? (lk6) ((HashMap) m7gVar.d).get(str) : null;
            if (lk6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            mk6 mk6Var = (mk6) lk6Var.a.get("content-type");
            String str3 = mk6Var == null ? null : mk6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = lk6Var.a();
                str2 = str3;
            } catch (IOException e) {
                xc4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                m7g m7gVar2 = t6gVar.b;
                lk6 lk6Var2 = m7gVar2 != null ? (lk6) ((ArrayList) m7gVar2.c).get(0) : null;
                if (lk6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = lk6Var2.a();
                } catch (IOException e2) {
                    xc4.g(e2, true);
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
