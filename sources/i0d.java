// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i0d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i0d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                o0d o0dVar = (o0d) this.b;
                nv0 nv0Var = (nv0) this.c;
                File file = (File) this.d;
                nv0Var.saveWebArchive(file.getAbsolutePath(), false, new i0d(o0dVar, nv0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                o0d o0dVar2 = (o0d) this.b;
                nv0 nv0Var2 = (nv0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                nv0Var2.evaluateJavascript(gl.w2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new vu0());
                try {
                    i1d i1dVar = new i1d(file2);
                    o0dVar2.b = i1dVar;
                    if (!((ArrayList) i1dVar.c).isEmpty()) {
                        aVar.a(((sj6) ((ArrayList) o0dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                m1d m1dVar = (m1d) this.b;
                avc avcVar = (avc) this.c;
                WebView webView = (WebView) this.d;
                dw5 dw5Var = (dw5) this.e;
                String str = (String) obj;
                gl.r(avcVar);
                synchronized (m1dVar.a) {
                    if (m1dVar.u || m1dVar.o != webView || m1dVar.p != dw5Var || m1dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        yc4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        m1dVar.q();
                        return;
                    } else {
                        if (!m1dVar.j(webView)) {
                            m1dVar.h();
                            return;
                        }
                        m1dVar.s = false;
                        m1dVar.r = true;
                        yc4.b("WEB proxy: Base64 bridge ready");
                        m1dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
