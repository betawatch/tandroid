// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        StringBuilder l = zzb.l("onDownloadStart ", str, " ", str2, " ");
        x07.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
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
            pe7 pe7Var = new pe7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ns3.q(ygc.t0).c(8, j)) {
                pe7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lw0Var.getContext());
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = qf6.M0(2131742471, null);
            qdVar.U = pl.U2(j > 0 ? qf6.a0(null, null, 2131742472, V, pl.j0(j, false, false)) : qf6.a0(null, null, 2131742473, V));
            alertDialog$Builder.j(qf6.M0(2131742470, null), new bh0(pe7Var, (byte) 15));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
