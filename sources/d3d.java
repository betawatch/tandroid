// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d3d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                j3d j3dVar = (j3d) this.b;
                yv0 yv0Var = (yv0) this.c;
                File file = (File) this.d;
                yv0Var.saveWebArchive(file.getAbsolutePath(), false, new d3d(j3dVar, yv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                j3d j3dVar2 = (j3d) this.b;
                yv0 yv0Var2 = (yv0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                yv0Var2.evaluateJavascript(gl.w2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new hv0());
                try {
                    d4d d4dVar = new d4d(file2);
                    j3dVar2.b = d4dVar;
                    if (!((ArrayList) d4dVar.c).isEmpty()) {
                        aVar.a(((ul6) ((ArrayList) j3dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                h4d h4dVar = (h4d) this.b;
                pxc pxcVar = (pxc) this.c;
                WebView webView = (WebView) this.d;
                fy5 fy5Var = (fy5) this.e;
                String str = (String) obj;
                gl.r(pxcVar);
                synchronized (h4dVar.a) {
                    if (h4dVar.u || h4dVar.o != webView || h4dVar.p != fy5Var || h4dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        ae4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        h4dVar.q();
                        return;
                    } else {
                        if (!h4dVar.j(webView)) {
                            h4dVar.h();
                            return;
                        }
                        h4dVar.s = false;
                        h4dVar.r = true;
                        ae4.b("WEB proxy: Base64 bridge ready");
                        h4dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
