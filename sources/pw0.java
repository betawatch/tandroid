// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        StringBuilder l = pvb.l("onDownloadStart ", str, " ", str2, " ");
        ez6.u(l, str3, " ", str4, " ");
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
            String V = ul.V(guessFileName);
            cf7 cf7Var = new cf7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ss3.q(uic.t0).c(8, j)) {
                cf7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qw0Var.getContext());
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = fg6.M0(2131742430, null);
            wdVar.U = ul.U2(j > 0 ? fg6.a0(null, null, 2131742431, V, ul.j0(j, false, false)) : fg6.a0(null, null, 2131742432, V));
            alertDialog$Builder.j(fg6.M0(2131742429, null), new wh0(cf7Var, (byte) 14));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().f(-2);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
