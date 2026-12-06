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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class a6d extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ f6d d;

    public a6d(f6d f6dVar, InputStream inputStream) {
        this.d = f6dVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String x2 = ul.x2(null, R.raw.instant);
            boolean z = j21.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(xg4.y("<script>\n", x2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        f6d f6dVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            z6d z6dVar = f6dVar.b;
            en6 en6Var = z6dVar != null ? (en6) ((HashMap) z6dVar.d).get(str) : null;
            if (en6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            fn6 fn6Var = (fn6) en6Var.a.get("content-type");
            String str3 = fn6Var == null ? null : fn6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = en6Var.a();
                str2 = str3;
            } catch (IOException e) {
                if4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                z6d z6dVar2 = f6dVar.b;
                en6 en6Var2 = z6dVar2 != null ? (en6) ((ArrayList) z6dVar2.c).get(0) : null;
                if (en6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = en6Var2.a();
                } catch (IOException e2) {
                    if4.g(e2, true);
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
