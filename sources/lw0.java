// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class lw0 implements DownloadListener {
    public final /* synthetic */ mw0 a;

    public lw0(mw0 mw0Var) {
        this.a = mw0Var;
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
        StringBuilder l = yqb.l("onDownloadStart ", str, " ", str2, " ");
        ow6.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
        mw0 mw0Var = this.a;
        mw0Var.b(sb);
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
            String U = hm.U(guessFileName);
            pc7 pc7Var = new pc7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) U, (byte) 9);
            if (sr3.q(aec.t0).c(8, j)) {
                pc7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mw0Var.getContext());
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = nd6.M0(2131742529, null);
            ieVar.U = hm.S2(j > 0 ? nd6.a0(null, null, 2131742530, U, hm.i0(j, false, false)) : nd6.a0(null, null, 2131742531, U));
            alertDialog$Builder.j(nd6.M0(2131742528, null), new zg0(pc7Var, (byte) 16));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
