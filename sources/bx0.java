// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bx0 implements DownloadListener {
    public final /* synthetic */ cx0 a;

    public bx0(cx0 cx0Var) {
        this.a = cx0Var;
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
        StringBuilder n = emb.n("onDownloadStart ", str, " ", str2, " ");
        ss6.x(n, str3, " ", str4, " ");
        n.append(j);
        String sb = n.toString();
        cx0 cx0Var = this.a;
        cx0Var.b(sb);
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
            sg7 sg7Var = new sg7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (au3.q(b6f.w0).c(8, j)) {
                sg7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cx0Var.getContext());
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = ki6.M0(2131742276, null);
            zeVar.X = nm.X2(j > 0 ? ki6.a0(null, null, 2131742277, V, nm.j0(j, false, false)) : ki6.a0(null, null, 2131742278, V));
            alertDialog$Builder.j(ki6.M0(2131742275, null), new ag0(sg7Var, (byte) 17));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
