// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cx0 implements DownloadListener {
    public final /* synthetic */ dx0 a;

    public cx0(dx0 dx0Var) {
        this.a = dx0Var;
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
        StringBuilder n = mob.n("onDownloadStart ", str, " ", str2, " ");
        zt6.x(n, str3, " ", str4, " ");
        n.append(j);
        String sb = n.toString();
        dx0 dx0Var = this.a;
        dx0Var.b(sb);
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
            String V = nm.V(guessFileName);
            yh7 yh7Var = new yh7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (bu3.q(t9f.w0).c(8, j)) {
                yh7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dx0Var.getContext());
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = fj6.M0(2131742241, null);
            zeVar.X = nm.X2(j > 0 ? fj6.a0(null, null, 2131742242, V, nm.j0(j, false, false)) : fj6.a0(null, null, 2131742243, V));
            alertDialog$Builder.j(fj6.M0(2131742240, null), new ag0(yh7Var, (byte) 17));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
