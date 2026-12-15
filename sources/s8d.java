// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s8d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ s8d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                y8d y8dVar = (y8d) this.b;
                uw0 uw0Var = (uw0) this.c;
                File file = (File) this.d;
                uw0Var.saveWebArchive(file.getAbsolutePath(), false, new s8d(y8dVar, uw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                y8d y8dVar2 = (y8d) this.b;
                uw0 uw0Var2 = (uw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                uw0Var2.evaluateJavascript(bm.y2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new dw0());
                try {
                    cia ciaVar = new cia(file2);
                    y8dVar2.b = ciaVar;
                    if (!((ArrayList) ciaVar.c).isEmpty()) {
                        aVar.a(((kp6) ((ArrayList) y8dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                w9d w9dVar = (w9d) this.b;
                f0d f0dVar = (f0d) this.c;
                WebView webView = (WebView) this.d;
                s16 s16Var = (s16) this.e;
                String str = (String) obj;
                bm.r(f0dVar);
                synchronized (w9dVar.a) {
                    if (w9dVar.u || w9dVar.o != webView || w9dVar.p != s16Var || w9dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        cg4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        w9dVar.q();
                        return;
                    } else {
                        if (!w9dVar.j(webView)) {
                            w9dVar.h();
                            return;
                        }
                        w9dVar.s = false;
                        w9dVar.r = true;
                        cg4.b("WEB proxy: Base64 bridge ready");
                        w9dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
