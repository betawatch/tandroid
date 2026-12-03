// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class jw0 implements DownloadListener {
    public final /* synthetic */ kw0 a;

    public jw0(kw0 kw0Var) {
        this.a = kw0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0046, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.substring(r2 + 1)) != false) goto L9;
     */
    @Override // android.webkit.DownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        String guessFileName;
        StringBuilder l = utb.l("onDownloadStart ", str, " ", str2, " ");
        ny6.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
        kw0 kw0Var = this.a;
        kw0Var.b(sb);
        try {
            if (str.startsWith("blob:")) {
                return;
            }
            try {
                List<String> pathSegments = Uri.parse(str).getPathSegments();
                guessFileName = pathSegments.get(pathSegments.size() - 1);
                int lastIndexOf = guessFileName.lastIndexOf(".");
                if (lastIndexOf > 0) {
                }
            } catch (Exception unused) {
            }
            guessFileName = URLUtil.guessFileName(str, str3, str4);
            String V = ol.V(guessFileName);
            pe7 pe7Var = new pe7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ms3.q(ygc.t0).c(8, j)) {
                pe7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kw0Var.getContext());
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = pf6.M0(2131742474, null);
            pdVar.U = ol.T2(j > 0 ? pf6.a0(null, null, 2131742475, V, ol.j0(j, false, false)) : pf6.a0(null, null, 2131742476, V));
            alertDialog$Builder.j(pf6.M0(2131742473, null), new ah0(pe7Var, (byte) 15));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                vub.X(textView, xtb.q7, null);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
