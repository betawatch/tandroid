// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class by0 implements DownloadListener {
    public final /* synthetic */ cy0 a;

    public by0(cy0 cy0Var) {
        this.a = cy0Var;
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
        StringBuilder m = ayb.m("onDownloadStart ", str, " ", str2, " ");
        qz6.w(m, str3, " ", str4, " ");
        m.append(j);
        String sb = m.toString();
        cy0 cy0Var = this.a;
        cy0Var.b(sb);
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
            String V = an.V(guessFileName);
            yn7 yn7Var = new yn7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (cx3.q(mfe.w0).c(8, j)) {
                yn7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cy0Var.getContext());
            df dfVar = alertDialog$Builder.a;
            dfVar.V = qo6.M0(2131742276, null);
            dfVar.X = an.X2(j > 0 ? qo6.a0(null, null, 2131742277, V, an.j0(j, false, false)) : qo6.a0(null, null, 2131742278, V));
            alertDialog$Builder.j(qo6.M0(2131742275, null), new tg0(yn7Var, (byte) 17));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
