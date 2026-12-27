// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class by0 implements DownloadListener {
    public final /* synthetic */ cy0 a;

    public by0(cy0 cy0Var) {
        this.a = cy0Var;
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
        StringBuilder m = uwb.m("onDownloadStart ", str, " ", str2, " ");
        cz6.w(m, str3, " ", str4, " ");
        m.append(j);
        String sb = m.toString();
        cy0 cy0Var = this.a;
        cy0Var.b(sb);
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
            String V = an.V(guessFileName);
            jn7 jn7Var = new jn7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (bx3.q(aee.w0).c(8, j)) {
                jn7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cy0Var.getContext());
            df dfVar = alertDialog$Builder.a;
            dfVar.V = oo6.M0(2131742276, null);
            dfVar.X = an.X2(j > 0 ? oo6.a0(null, null, 2131742277, V, an.j0(j, false, false)) : oo6.a0(null, null, 2131742278, V));
            alertDialog$Builder.j(oo6.M0(2131742275, null), new tg0(jn7Var, (byte) 17));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
