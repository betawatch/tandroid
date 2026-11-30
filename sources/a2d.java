// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a2d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a2d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                g2d g2dVar = (g2d) this.b;
                nv0 nv0Var = (nv0) this.c;
                File file = (File) this.d;
                nv0Var.saveWebArchive(file.getAbsolutePath(), false, new a2d(g2dVar, nv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                g2d g2dVar2 = (g2d) this.b;
                nv0 nv0Var2 = (nv0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                nv0Var2.evaluateJavascript(hl.w2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new vu0());
                try {
                    a3d a3dVar = new a3d(file2);
                    g2dVar2.b = a3dVar;
                    if (!((ArrayList) a3dVar.c).isEmpty()) {
                        aVar.a(((wk6) ((ArrayList) g2dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                e3d e3dVar = (e3d) this.b;
                kwc kwcVar = (kwc) this.c;
                WebView webView = (WebView) this.d;
                gx5 gx5Var = (gx5) this.e;
                String str = (String) obj;
                hl.r(kwcVar);
                synchronized (e3dVar.a) {
                    if (e3dVar.u || e3dVar.o != webView || e3dVar.p != gx5Var || e3dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        ed4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        e3dVar.q();
                        return;
                    } else {
                        if (!e3dVar.j(webView)) {
                            e3dVar.h();
                            return;
                        }
                        e3dVar.s = false;
                        e3dVar.r = true;
                        ed4.b("WEB proxy: Base64 bridge ready");
                        e3dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
