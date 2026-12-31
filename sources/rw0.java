// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class rw0 implements DownloadListener {
    public final /* synthetic */ sw0 a;

    public rw0(sw0 sw0Var) {
        this.a = sw0Var;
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
        StringBuilder o = loa.o("onDownloadStart ", str, " ", str2, " ");
        dd8.r(o, str3, " ", str4, " ");
        o.append(j);
        String sb = o.toString();
        sw0 sw0Var = this.a;
        sw0Var.b(sb);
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
            vd7 vd7Var = new vd7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (ls3.q(zhf.w0).c(8, j)) {
                vd7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sw0Var.getContext());
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = rf6.M0(2131742239, null);
            bfVar.X = pm.X2(j > 0 ? rf6.a0(null, null, 2131742240, V, pm.j0(j, false, false)) : rf6.a0(null, null, 2131742241, V));
            alertDialog$Builder.j(rf6.M0(2131742238, null), new uf0(vd7Var, (byte) 17));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-2);
            if (textView != null) {
                bwe.X(textView, ave.k7, null);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
