// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class pw0 implements DownloadListener {
    public final /* synthetic */ qw0 a;

    public pw0(qw0 qw0Var) {
        this.a = qw0Var;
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
        StringBuilder l = m0c.l("onDownloadStart ", str, " ", str2, " ");
        j47.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
        qw0 qw0Var = this.a;
        qw0Var.b(sb);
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
            String V = bm.V(guessFileName);
            di7 di7Var = new di7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ot3.q(znc.t0).c(8, j)) {
                di7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qw0Var.getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = wi6.M0(2131742304, null);
            deVar.U = bm.W2(j > 0 ? wi6.a0(null, null, 2131742305, V, bm.j0(j, false, false)) : wi6.a0(null, null, 2131742306, V));
            alertDialog$Builder.j(wi6.M0(2131742303, null), new mh0(di7Var, (byte) 15));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
