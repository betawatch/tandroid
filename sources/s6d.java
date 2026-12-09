// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s6d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ s6d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                z6d z6dVar = (z6d) this.b;
                vw0 vw0Var = (vw0) this.c;
                File file = (File) this.d;
                vw0Var.saveWebArchive(file.getAbsolutePath(), false, new s6d(z6dVar, vw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                z6d z6dVar2 = (z6d) this.b;
                vw0 vw0Var2 = (vw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                vw0Var2.evaluateJavascript(bm.y2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new ew0());
                try {
                    uga ugaVar = new uga(file2);
                    z6dVar2.b = ugaVar;
                    if (!((ArrayList) ugaVar.c).isEmpty()) {
                        aVar.a(((ko6) ((ArrayList) z6dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                x7d x7dVar = (x7d) this.b;
                szc szcVar = (szc) this.c;
                WebView webView = (WebView) this.d;
                t06 t06Var = (t06) this.e;
                String str = (String) obj;
                bm.r(szcVar);
                synchronized (x7dVar.a) {
                    if (x7dVar.u || x7dVar.o != webView || x7dVar.p != t06Var || x7dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        mf4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        x7dVar.q();
                        return;
                    } else {
                        if (!x7dVar.j(webView)) {
                            x7dVar.h();
                            return;
                        }
                        x7dVar.s = false;
                        x7dVar.r = true;
                        mf4.b("WEB proxy: Base64 bridge ready");
                        x7dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
