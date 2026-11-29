// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class t0d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t0d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                z0d z0dVar = (z0d) this.b;
                mw0 mw0Var = (mw0) this.c;
                File file = (File) this.d;
                mw0Var.saveWebArchive(file.getAbsolutePath(), false, new t0d(z0dVar, mw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                z0d z0dVar2 = (z0d) this.b;
                mw0 mw0Var2 = (mw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                mw0Var2.evaluateJavascript(hm.v2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new vv0());
                try {
                    t1d t1dVar = new t1d(file2);
                    z0dVar2.b = t1dVar;
                    if (!((ArrayList) t1dVar.c).isEmpty()) {
                        aVar.a(((nk6) ((ArrayList) z0dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                x1d x1dVar = (x1d) this.b;
                pzc pzcVar = (pzc) this.c;
                WebView webView = (WebView) this.d;
                yw5 yw5Var = (yw5) this.e;
                String str = (String) obj;
                hm.r(pzcVar);
                synchronized (x1dVar.a) {
                    if (x1dVar.u || x1dVar.o != webView || x1dVar.p != yw5Var || x1dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        fd4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        x1dVar.q();
                        return;
                    } else {
                        if (!x1dVar.j(webView)) {
                            x1dVar.h();
                            return;
                        }
                        x1dVar.s = false;
                        x1dVar.r = true;
                        fd4.b("WEB proxy: Base64 bridge ready");
                        x1dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
