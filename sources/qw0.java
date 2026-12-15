// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ rw0 b;

    public qw0(rw0 rw0Var, WebView webView) {
        this.b = rw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        uw0 uw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            uw0Var.b(sb.toString());
        } else {
            uw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!bm.N1(uw0Var.getContext())) {
                return true;
            }
            Context context = uw0Var.getContext();
            zw0 zw0Var = uw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw0Var == null ? null : zw0Var.e, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = ii6.M0(2131752063, null);
            deVar.U = bm.Q2(ii6.M0(2131752064, null), -1, 0, new ct0(this, (byte) 4), null);
            alertDialog$Builder.j(ii6.M0(2131747473, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            cg4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        zw0 zw0Var = this.b.e.R;
        if (zw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = zw0.R0;
            zw0Var.E(parse, null, !zw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
