// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nw0 implements DownloadListener {
    public final /* synthetic */ ow0 a;

    public nw0(ow0 ow0Var) {
        this.a = ow0Var;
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
        StringBuilder n = dja.n("onDownloadStart ", str, " ", str2, " ");
        s98.r(n, str3, " ", str4, " ");
        n.append(j);
        String sb = n.toString();
        ow0 ow0Var = this.a;
        ow0Var.b(sb);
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
            String V = pm.V(guessFileName);
            ib7 ib7Var = new ib7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (cr3.q(yhf.w0).c(8, j)) {
                ib7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ow0Var.getContext());
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = md6.M0(2131742177, null);
            bfVar.X = pm.X2(j > 0 ? md6.a0(null, null, 2131742178, V, pm.j0(j, false, false)) : md6.a0(null, null, 2131742179, V));
            alertDialog$Builder.j(md6.M0(2131742176, null), new tf0(ib7Var, (byte) 17));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                fwe.X(textView, eve.k7, null);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
