// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d3f implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d3f(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                k3f k3fVar = (k3f) this.b;
                cy0 cy0Var = (cy0) this.c;
                File file = (File) this.d;
                cy0Var.saveWebArchive(file.getAbsolutePath(), false, new d3f(k3fVar, cy0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                k3f k3fVar2 = (k3f) this.b;
                cy0 cy0Var2 = (cy0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                cy0Var2.evaluateJavascript(an.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new lx0());
                try {
                    e4f e4fVar = new e4f(file2);
                    k3fVar2.b = e4fVar;
                    if (!((ArrayList) e4fVar.c).isEmpty()) {
                        aVar.a(((rv6) ((ArrayList) k3fVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                i4f i4fVar = (i4f) this.b;
                nke nkeVar = (nke) this.c;
                WebView webView = (WebView) this.d;
                v76 v76Var = (v76) this.e;
                String str = (String) obj;
                an.r(nkeVar);
                synchronized (i4fVar.a) {
                    if (i4fVar.u || i4fVar.o != webView || i4fVar.p != v76Var || i4fVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        lk4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        i4fVar.q();
                        return;
                    } else {
                        if (!i4fVar.j(webView)) {
                            i4fVar.h();
                            return;
                        }
                        i4fVar.s = false;
                        i4fVar.r = true;
                        lk4.b("WEB proxy: Base64 bridge ready");
                        i4fVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
