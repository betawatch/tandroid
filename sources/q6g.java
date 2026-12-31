// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class q6g implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q6g(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                x6g x6gVar = (x6g) this.b;
                sw0 sw0Var = (sw0) this.c;
                File file = (File) this.d;
                sw0Var.saveWebArchive(file.getAbsolutePath(), false, new q6g(x6gVar, sw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                x6g x6gVar2 = (x6g) this.b;
                sw0 sw0Var2 = (sw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                sw0Var2.evaluateJavascript(pm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new bw0());
                try {
                    sca scaVar = new sca(file2);
                    x6gVar2.b = scaVar;
                    if (!((ArrayList) scaVar.c).isEmpty()) {
                        aVar.a(((pm6) ((ArrayList) x6gVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                v7g v7gVar = (v7g) this.b;
                gmf gmfVar = (gmf) this.c;
                WebView webView = (WebView) this.d;
                vy5 vy5Var = (vy5) this.e;
                String str = (String) obj;
                pm.r(gmfVar);
                synchronized (v7gVar.a) {
                    if (v7gVar.u || v7gVar.o != webView || v7gVar.p != vy5Var || v7gVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        qe4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        v7gVar.q();
                        return;
                    } else {
                        if (!v7gVar.j(webView)) {
                            v7gVar.h();
                            return;
                        }
                        v7gVar.s = false;
                        v7gVar.r = true;
                        qe4.b("WEB proxy: Base64 bridge ready");
                        v7gVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
