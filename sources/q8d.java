// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q8d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q8d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                w8d w8dVar = (w8d) this.b;
                uw0 uw0Var = (uw0) this.c;
                File file = (File) this.d;
                uw0Var.saveWebArchive(file.getAbsolutePath(), false, new q8d(w8dVar, uw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                w8d w8dVar2 = (w8d) this.b;
                uw0 uw0Var2 = (uw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                uw0Var2.evaluateJavascript(bm.y2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new dw0());
                try {
                    aia aiaVar = new aia(file2);
                    w8dVar2.b = aiaVar;
                    if (!((ArrayList) aiaVar.c).isEmpty()) {
                        aVar.a(((ip6) ((ArrayList) w8dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                u9d u9dVar = (u9d) this.b;
                d0d d0dVar = (d0d) this.c;
                WebView webView = (WebView) this.d;
                q16 q16Var = (q16) this.e;
                String str = (String) obj;
                bm.r(d0dVar);
                synchronized (u9dVar.a) {
                    if (u9dVar.u || u9dVar.o != webView || u9dVar.p != q16Var || u9dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        cg4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        u9dVar.q();
                        return;
                    } else {
                        if (!u9dVar.j(webView)) {
                            u9dVar.h();
                            return;
                        }
                        u9dVar.s = false;
                        u9dVar.r = true;
                        cg4.b("WEB proxy: Base64 bridge ready");
                        u9dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
