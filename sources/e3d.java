// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e3d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                k3d k3dVar = (k3d) this.b;
                yv0 yv0Var = (yv0) this.c;
                File file = (File) this.d;
                yv0Var.saveWebArchive(file.getAbsolutePath(), false, new e3d(k3dVar, yv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                k3d k3dVar2 = (k3d) this.b;
                yv0 yv0Var2 = (yv0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                yv0Var2.evaluateJavascript(gl.w2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new hv0());
                try {
                    e4d e4dVar = new e4d(file2);
                    k3dVar2.b = e4dVar;
                    if (!((ArrayList) e4dVar.c).isEmpty()) {
                        aVar.a(((tl6) ((ArrayList) k3dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                j4d j4dVar = (j4d) this.b;
                pxc pxcVar = (pxc) this.c;
                WebView webView = (WebView) this.d;
                ey5 ey5Var = (ey5) this.e;
                String str = (String) obj;
                gl.r(pxcVar);
                synchronized (j4dVar.a) {
                    if (j4dVar.u || j4dVar.o != webView || j4dVar.p != ey5Var || j4dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        zd4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        j4dVar.q();
                        return;
                    } else {
                        if (!j4dVar.j(webView)) {
                            j4dVar.h();
                            return;
                        }
                        j4dVar.s = false;
                        j4dVar.r = true;
                        zd4.b("WEB proxy: Base64 bridge ready");
                        j4dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
