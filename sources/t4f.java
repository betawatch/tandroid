// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t4f implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t4f(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                z4f z4fVar = (z4f) this.b;
                cy0 cy0Var = (cy0) this.c;
                File file = (File) this.d;
                cy0Var.saveWebArchive(file.getAbsolutePath(), false, new t4f(z4fVar, cy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                z4f z4fVar2 = (z4f) this.b;
                cy0 cy0Var2 = (cy0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                cy0Var2.evaluateJavascript(an.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new lx0());
                try {
                    t5f t5fVar = new t5f(file2);
                    z4fVar2.b = t5fVar;
                    if (!((ArrayList) t5fVar.c).isEmpty()) {
                        aVar.a(((tv6) ((ArrayList) z4fVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                x5f x5fVar = (x5f) this.b;
                yle yleVar = (yle) this.c;
                WebView webView = (WebView) this.d;
                x76 x76Var = (x76) this.e;
                String str = (String) obj;
                an.r(yleVar);
                synchronized (x5fVar.a) {
                    if (x5fVar.u || x5fVar.o != webView || x5fVar.p != x76Var || x5fVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        mk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        x5fVar.q();
                        return;
                    } else {
                        if (!x5fVar.j(webView)) {
                            x5fVar.h();
                            return;
                        }
                        x5fVar.s = false;
                        x5fVar.r = true;
                        mk4.b("WEB proxy: Base64 bridge ready");
                        x5fVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
