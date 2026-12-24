// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mld implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mld(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                sld sldVar = (sld) this.b;
                hy0 hy0Var = (hy0) this.c;
                File file = (File) this.d;
                hy0Var.saveWebArchive(file.getAbsolutePath(), false, new mld(sldVar, hy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                sld sldVar2 = (sld) this.b;
                hy0 hy0Var2 = (hy0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                hy0Var2.evaluateJavascript(cn.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new qx0());
                try {
                    qra qraVar = new qra(file2);
                    sldVar2.b = qraVar;
                    if (!((ArrayList) qraVar.c).isEmpty()) {
                        aVar.a(((aw6) ((ArrayList) sldVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                smd smdVar = (smd) this.b;
                d0d d0dVar = (d0d) this.c;
                WebView webView = (WebView) this.d;
                f86 f86Var = (f86) this.e;
                String str = (String) obj;
                cn.r(d0dVar);
                synchronized (smdVar.a) {
                    if (smdVar.u || smdVar.o != webView || smdVar.p != f86Var || smdVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        tk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        smdVar.q();
                        return;
                    } else {
                        if (!smdVar.j(webView)) {
                            smdVar.h();
                            return;
                        }
                        smdVar.s = false;
                        smdVar.r = true;
                        tk4.b("WEB proxy: Base64 bridge ready");
                        smdVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
