// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gy0 implements DownloadListener {
    public final /* synthetic */ hy0 a;

    public gy0(hy0 hy0Var) {
        this.a = hy0Var;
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
        StringBuilder l = xyb.l("onDownloadStart ", str, " ", str2, " ");
        yz6.v(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
        hy0 hy0Var = this.a;
        hy0Var.b(sb);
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
            fo7 fo7Var = new fo7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ix3.q(hwc.w0).c(8, j)) {
                fo7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hy0Var.getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = xo6.M0(2131742273, null);
            efVar.X = cn.W2(j > 0 ? xo6.a0(null, null, 2131742274, V, cn.j0(j, false, false)) : xo6.a0(null, null, 2131742275, V));
            alertDialog$Builder.j(xo6.M0(2131742272, null), new wg0(fo7Var, (byte) 17));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
