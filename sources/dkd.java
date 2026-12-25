// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dkd implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dkd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                jkd jkdVar = (jkd) this.b;
                gy0 gy0Var = (gy0) this.c;
                File file = (File) this.d;
                gy0Var.saveWebArchive(file.getAbsolutePath(), false, new dkd(jkdVar, gy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                jkd jkdVar2 = (jkd) this.b;
                gy0 gy0Var2 = (gy0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                gy0Var2.evaluateJavascript(cn.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new px0());
                try {
                    qqa qqaVar = new qqa(file2);
                    jkdVar2.b = qqaVar;
                    if (!((ArrayList) qqaVar.c).isEmpty()) {
                        aVar.a(((xv6) ((ArrayList) jkdVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                kld kldVar = (kld) this.b;
                l1d l1dVar = (l1d) this.c;
                WebView webView = (WebView) this.d;
                c86 c86Var = (c86) this.e;
                String str = (String) obj;
                cn.r(l1dVar);
                synchronized (kldVar.a) {
                    if (kldVar.u || kldVar.o != webView || kldVar.p != c86Var || kldVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        rk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        kldVar.q();
                        return;
                    } else {
                        if (!kldVar.j(webView)) {
                            kldVar.h();
                            return;
                        }
                        kldVar.s = false;
                        kldVar.r = true;
                        rk4.b("WEB proxy: Base64 bridge ready");
                        kldVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
