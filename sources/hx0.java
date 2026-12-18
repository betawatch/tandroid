// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class hx0 implements DownloadListener {
    public final /* synthetic */ ix0 a;

    public hx0(ix0 ix0Var) {
        this.a = ix0Var;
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
        StringBuilder j2 = cyb.j("onDownloadStart ", str, " ", str2, " ");
        ny6.v(j2, str3, " ", str4, " ");
        j2.append(j);
        String sb = j2.toString();
        ix0 ix0Var = this.a;
        ix0Var.b(sb);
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
            String V = cm.V(guessFileName);
            nm7 nm7Var = new nm7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (bw3.q(ztc.w0).c(8, j)) {
                nm7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ix0Var.getContext());
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = on6.M0(2131742349, null);
            eeVar.X = cm.V2(j > 0 ? on6.a0(null, null, 2131742350, V, cm.j0(j, false, false)) : on6.a0(null, null, 2131742351, V));
            alertDialog$Builder.j(on6.M0(2131742348, null), new xh0(nm7Var, (byte) 15));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
