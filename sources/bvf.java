// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bvf implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bvf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                jvf jvfVar = (jvf) this.b;
                cx0 cx0Var = (cx0) this.c;
                File file = (File) this.d;
                cx0Var.saveWebArchive(file.getAbsolutePath(), false, new bvf(jvfVar, cx0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                jvf jvfVar2 = (jvf) this.b;
                cx0 cx0Var2 = (cx0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                cx0Var2.evaluateJavascript(nm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new lw0());
                try {
                    fha fhaVar = new fha(file2);
                    jvfVar2.b = fhaVar;
                    if (!((ArrayList) fhaVar.c).isEmpty()) {
                        aVar.a(((lp6) ((ArrayList) jvfVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                iwf iwfVar = (iwf) this.b;
                ocf ocfVar = (ocf) this.c;
                WebView webView = (WebView) this.d;
                f26 f26Var = (f26) this.e;
                String str = (String) obj;
                nm.r(ocfVar);
                synchronized (iwfVar.a) {
                    if (iwfVar.u || iwfVar.o != webView || iwfVar.p != f26Var || iwfVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        tg4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        iwfVar.q();
                        return;
                    } else {
                        if (!iwfVar.j(webView)) {
                            iwfVar.h();
                            return;
                        }
                        iwfVar.s = false;
                        iwfVar.r = true;
                        tg4.b("WEB proxy: Base64 bridge ready");
                        iwfVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
