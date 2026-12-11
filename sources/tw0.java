// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        StringBuilder l = gwb.l("onDownloadStart ", str, " ", str2, " ");
        xz6.u(l, str3, " ", str4, " ");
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
            String V = am.V(guessFileName);
            vf7 vf7Var = new vf7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (us3.q(djc.t0).c(8, j)) {
                vf7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uw0Var.getContext());
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = jh6.M0(2131742407, null);
            ceVar.U = am.V2(j > 0 ? jh6.a0(null, null, 2131742408, V, am.j0(j, false, false)) : jh6.a0(null, null, 2131742409, V));
            alertDialog$Builder.j(jh6.M0(2131742406, null), new mh0(vf7Var, (byte) 15));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
