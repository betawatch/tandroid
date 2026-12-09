// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class uw0 implements DownloadListener {
    public final /* synthetic */ vw0 a;

    public uw0(vw0 vw0Var) {
        this.a = vw0Var;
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
        StringBuilder l = kwb.l("onDownloadStart ", str, " ", str2, " ");
        j07.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
        vw0 vw0Var = this.a;
        vw0Var.b(sb);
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
            ig7 ig7Var = new ig7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ws3.q(njc.t0).c(8, j)) {
                ig7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vw0Var.getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = kh6.M0(2131742421, null);
            deVar.U = bm.V2(j > 0 ? kh6.a0(null, null, 2131742422, V, bm.j0(j, false, false)) : kh6.a0(null, null, 2131742423, V));
            alertDialog$Builder.j(kh6.M0(2131742420, null), new lh0(ig7Var, (byte) 15));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
