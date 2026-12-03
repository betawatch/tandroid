// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c4d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.a) {
            case 0:
                i4d i4dVar = (i4d) this.b;
                kw0 kw0Var = (kw0) this.c;
                File file = (File) this.d;
                kw0Var.saveWebArchive(file.getAbsolutePath(), false, new c4d(i4dVar, kw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                i4d i4dVar2 = (i4d) this.b;
                kw0 kw0Var2 = (kw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                kw0Var2.evaluateJavascript(ol.w2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new tv0());
                try {
                    c5d c5dVar = new c5d(file2);
                    i4dVar2.b = c5dVar;
                    if (!((ArrayList) c5dVar.c).isEmpty()) {
                        aVar.a(((nm6) ((ArrayList) i4dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                g5d g5dVar = (g5d) this.b;
                kyc kycVar = (kyc) this.c;
                WebView webView = (WebView) this.d;
                yy5 yy5Var = (yy5) this.e;
                String str = (String) obj;
                ol.r(kycVar);
                synchronized (g5dVar.a) {
                    if (g5dVar.u || g5dVar.o != webView || g5dVar.p != yy5Var || g5dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        ue4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        g5dVar.q();
                        return;
                    } else {
                        if (!g5dVar.j(webView)) {
                            g5dVar.h();
                            return;
                        }
                        g5dVar.s = false;
                        g5dVar.r = true;
                        ue4.b("WEB proxy: Base64 bridge ready");
                        g5dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
