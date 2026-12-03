// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class d4d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                j4d j4dVar = (j4d) this.b;
                kw0 kw0Var = (kw0) this.c;
                File file = (File) this.d;
                kw0Var.saveWebArchive(file.getAbsolutePath(), false, new d4d(j4dVar, kw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                j4d j4dVar2 = (j4d) this.b;
                kw0 kw0Var2 = (kw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                kw0Var2.evaluateJavascript(ol.w2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new tv0());
                try {
                    d5d d5dVar = new d5d(file2);
                    j4dVar2.b = d5dVar;
                    if (!((ArrayList) d5dVar.c).isEmpty()) {
                        aVar.a(((om6) ((ArrayList) j4dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                h5d h5dVar = (h5d) this.b;
                lyc lycVar = (lyc) this.c;
                WebView webView = (WebView) this.d;
                zy5 zy5Var = (zy5) this.e;
                String str = (String) obj;
                ol.r(lycVar);
                synchronized (h5dVar.a) {
                    if (h5dVar.u || h5dVar.o != webView || h5dVar.p != zy5Var || h5dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        ve4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        h5dVar.q();
                        return;
                    } else {
                        if (!h5dVar.j(webView)) {
                            h5dVar.h();
                            return;
                        }
                        h5dVar.s = false;
                        h5dVar.r = true;
                        ve4.b("WEB proxy: Base64 bridge ready");
                        h5dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
