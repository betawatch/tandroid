// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        StringBuilder l = l4c.l("onDownloadStart ", str, " ", str2, " ");
        e37.u(l, str3, " ", str4, " ");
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
            wg7 wg7Var = new wg7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (lt3.q(glc.t0).c(8, j)) {
                wg7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uw0Var.getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = ii6.M0(2131742387, null);
            deVar.U = bm.V2(j > 0 ? ii6.a0(null, null, 2131742388, V, bm.j0(j, false, false)) : ii6.a0(null, null, 2131742389, V));
            alertDialog$Builder.j(ii6.M0(2131742386, null), new mh0(wg7Var, (byte) 15));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                gzb.X(textView, eyb.k7, null);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
