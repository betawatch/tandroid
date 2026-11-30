// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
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
        StringBuilder l = mqb.l("onDownloadStart ", str, " ", str2, " ");
        uv6.u(l, str3, " ", str4, " ");
        l.append(j);
        String sb = l.toString();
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
            String V = gl.V(guessFileName);
            tb7 tb7Var = new tb7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (vq3.q(pdc.t0).c(8, j)) {
                tb7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nv0Var.getContext());
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = sc6.M0(2131742553, null);
            hdVar.U = gl.T2(j > 0 ? sc6.a0(null, null, 2131742554, V, gl.j0(j, false, false)) : sc6.a0(null, null, 2131742555, V));
            alertDialog$Builder.j(sc6.M0(2131742552, null), new tg0(tb7Var, (byte) 14));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
