// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class tw0 implements DownloadListener {
    public final /* synthetic */ uw0 a;

    public tw0(uw0 uw0Var) {
        this.a = uw0Var;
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
        StringBuilder l = j4c.l("onDownloadStart ", str, " ", str2, " ");
        d37.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
        uw0 uw0Var = this.a;
        uw0Var.b(sb);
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
            vg7 vg7Var = new vg7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (kt3.q(dlc.t0).c(8, j)) {
                vg7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uw0Var.getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = hi6.M0(2131742387, null);
            deVar.U = bm.V2(j > 0 ? hi6.a0(null, null, 2131742388, V, bm.j0(j, false, false)) : hi6.a0(null, null, 2131742389, V));
            alertDialog$Builder.j(hi6.M0(2131742386, null), new mh0(vg7Var, (byte) 15));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
