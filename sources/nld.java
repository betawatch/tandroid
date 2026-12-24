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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nld extends WebViewClient {
    public boolean a = true;
    public boolean b;
    public final /* synthetic */ InputStream c;
    public final /* synthetic */ sld d;

    public nld(sld sldVar, InputStream inputStream) {
        this.d = sldVar;
        this.c = inputStream;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InputStream a;
        String str2;
        if (this.a) {
            this.a = false;
            String z2 = cn.z2(null, R.raw.instant);
            boolean z = g41.a;
            return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(yz6.m("<script>\n", z2.replace("$DEBUG$", "true"), "\n</script>").getBytes(StandardCharsets.UTF_8)));
        }
        sld sldVar = this.d;
        if (str == null || !str.endsWith("/index.html")) {
            qra qraVar = sldVar.b;
            aw6 aw6Var = qraVar != null ? (aw6) ((HashMap) qraVar.d).get(str) : null;
            if (aw6Var == null) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            bw6 bw6Var = (bw6) aw6Var.a.get("content-type");
            String str3 = bw6Var == null ? null : bw6Var.a;
            if (!"text/html".equalsIgnoreCase(str3) && !"text/css".equalsIgnoreCase(str3)) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
            }
            try {
                a = aw6Var.a();
                str2 = str3;
            } catch (IOException e) {
                tk4.g(e, true);
                return new WebResourceResponse("text/plain", "utf-8", 503, "Server error", null, null);
            }
        } else {
            str2 = "application/octet-stream";
            if (this.b) {
                qra qraVar2 = sldVar.b;
                aw6 aw6Var2 = qraVar2 != null ? (aw6) ((ArrayList) qraVar2.c).get(0) : null;
                if (aw6Var2 == null) {
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", null, null);
                }
                try {
                    a = aw6Var2.a();
                } catch (IOException e2) {
                    tk4.g(e2, true);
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
