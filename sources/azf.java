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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class azf extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ fzf d;

    public azf(fzf fzfVar, InputStream inputStream) {
        this.d = fzfVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = nm.z2(null, R.raw.instant);
            boolean z = z21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(zt6.o("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        fzf fzfVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            zia ziaVar = fzfVar.b;
            gq6 gq6Var = ziaVar != null ? (gq6) ((HashMap) ziaVar.d).get(str) : null;
            if (gq6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            hq6 hq6Var = (hq6) gq6Var.a.get("content-type");
            String str3 = hq6Var == null ? null : hq6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = gq6Var.a();
                str2 = str3;
            } catch (IOException e) {
                ug4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                zia ziaVar2 = fzfVar.b;
                gq6 gq6Var2 = ziaVar2 != null ? (gq6) ((ArrayList) ziaVar2.c).get(0) : null;
                if (gq6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = gq6Var2.a();
                } catch (IOException e2) {
                    ug4.g(e2, true);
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
