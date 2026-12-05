// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class kw0 implements DownloadListener {
    public final /* synthetic */ lw0 a;

    public kw0(lw0 lw0Var) {
        this.a = lw0Var;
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
        StringBuilder m = wub.m("onDownloadStart ", str, " ", str2, " ");
        wx6.v(m, str3, " ", str4, " ");
        m.append(j);
        String sb = m.toString();
        lw0 lw0Var = this.a;
        lw0Var.b(sb);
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
            String V = pl.V(guessFileName);
            ze7 ze7Var = new ze7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (os3.q(nic.t0).c(8, j)) {
                ze7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lw0Var.getContext());
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = ag6.M0(2131742429, null);
            qdVar.U = pl.U2(j > 0 ? ag6.a0(null, null, 2131742430, V, pl.j0(j, false, false)) : ag6.a0(null, null, 2131742431, V));
            alertDialog$Builder.j(ag6.M0(2131742428, null), new bh0(ze7Var, (byte) 15));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                jwb.X(textView, lvb.q7, null);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
