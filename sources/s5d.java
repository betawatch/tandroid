// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s5d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ s5d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                y5d y5dVar = (y5d) this.b;
                lw0 lw0Var = (lw0) this.c;
                File file = (File) this.d;
                lw0Var.saveWebArchive(file.getAbsolutePath(), false, new s5d(y5dVar, lw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                y5d y5dVar2 = (y5d) this.b;
                lw0 lw0Var2 = (lw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                lw0Var2.evaluateJavascript(pl.x2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new uv0());
                try {
                    s6d s6dVar = new s6d(file2);
                    y5dVar2.b = s6dVar;
                    if (!((ArrayList) s6dVar.c).isEmpty()) {
                        aVar.a(((zm6) ((ArrayList) y5dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                w6d w6dVar = (w6d) this.b;
                tyc tycVar = (tyc) this.c;
                WebView webView = (WebView) this.d;
                kz5 kz5Var = (kz5) this.e;
                String str = (String) obj;
                pl.r(tycVar);
                synchronized (w6dVar.a) {
                    if (w6dVar.u || w6dVar.o != webView || w6dVar.p != kz5Var || w6dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        ef4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        w6dVar.q();
                        return;
                    } else {
                        if (!w6dVar.j(webView)) {
                            w6dVar.h();
                            return;
                        }
                        w6dVar.s = false;
                        w6dVar.r = true;
                        ef4.b("WEB proxy: Base64 bridge ready");
                        w6dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
