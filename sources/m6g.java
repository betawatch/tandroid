// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m6g implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m6g(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                t6g t6gVar = (t6g) this.b;
                ow0 ow0Var = (ow0) this.c;
                File file = (File) this.d;
                ow0Var.saveWebArchive(file.getAbsolutePath(), false, new m6g(t6gVar, ow0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                t6g t6gVar2 = (t6g) this.b;
                ow0 ow0Var2 = (ow0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                ow0Var2.evaluateJavascript(pm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new xv0());
                try {
                    m7g m7gVar = new m7g(file2);
                    t6gVar2.b = m7gVar;
                    if (!((ArrayList) m7gVar.c).isEmpty()) {
                        aVar.a(((lk6) ((ArrayList) t6gVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                q7g q7gVar = (q7g) this.b;
                gmf gmfVar = (gmf) this.c;
                WebView webView = (WebView) this.d;
                tw5 tw5Var = (tw5) this.e;
                String str = (String) obj;
                pm.r(gmfVar);
                synchronized (q7gVar.a) {
                    if (q7gVar.u || q7gVar.o != webView || q7gVar.p != tw5Var || q7gVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        xc4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        q7gVar.q();
                        return;
                    } else {
                        if (!q7gVar.j(webView)) {
                            q7gVar.h();
                            return;
                        }
                        q7gVar.s = false;
                        q7gVar.r = true;
                        xc4.b("WEB proxy: Base64 bridge ready");
                        q7gVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
