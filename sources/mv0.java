// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mv0 implements DownloadListener {
    public final /* synthetic */ nv0 a;

    public mv0(nv0 nv0Var) {
        this.a = nv0Var;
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
        StringBuilder m = irb.m("onDownloadStart ", str, " ", str2, " ");
        uv6.v(m, str3, " ", str4, " ");
        m.append(j);
        String sb = m.toString();
        nv0 nv0Var = this.a;
        nv0Var.b(sb);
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
            String V = hl.V(guessFileName);
            vc7 vc7Var = new vc7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (yq3.q(wec.t0).c(8, j)) {
                vc7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nv0Var.getContext());
            id idVar = alertDialog$Builder.a;
            idVar.S = xd6.M0(2131742480, null);
            idVar.U = hl.T2(j > 0 ? xd6.a0(null, null, 2131742481, V, hl.j0(j, false, false)) : xd6.a0(null, null, 2131742482, V));
            alertDialog$Builder.j(xd6.M0(2131742479, null), new tg0(vc7Var, (byte) 14));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
