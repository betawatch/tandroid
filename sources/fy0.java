// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fy0 implements DownloadListener {
    public final /* synthetic */ gy0 a;

    public fy0(gy0 gy0Var) {
        this.a = gy0Var;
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
        StringBuilder m = bxb.m("onDownloadStart ", str, " ", str2, " ");
        jz6.w(m, str3, " ", str4, " ");
        m.append(j);
        String sb = m.toString();
        gy0 gy0Var = this.a;
        gy0Var.b(sb);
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
            String V = cn.V(guessFileName);
            rn7 rn7Var = new rn7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (gx3.q(yuc.w0).c(8, j)) {
                rn7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gy0Var.getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = uo6.M0(2131742276, null);
            efVar.X = cn.W2(j > 0 ? uo6.a0(null, null, 2131742277, V, cn.j0(j, false, false)) : uo6.a0(null, null, 2131742278, V));
            alertDialog$Builder.j(uo6.M0(2131742275, null), new wg0(rn7Var, (byte) 17));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
