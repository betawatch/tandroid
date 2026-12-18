// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ex0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ fx0 b;

    public ex0(fx0 fx0Var, WebView webView) {
        this.b = fx0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        ix0 ix0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            ix0Var.b(sb.toString());
        } else {
            ix0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!cm.N1(ix0Var.getContext())) {
                return true;
            }
            Context context = ix0Var.getContext();
            nx0 nx0Var = ix0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nx0Var == null ? null : nx0Var.e, context);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = on6.M0(2131752063, null);
            eeVar.X = cm.Q2(on6.M0(2131752064, null), -1, 0, new rt0(this, (byte) 3), null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            eeVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            pj4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        nx0 nx0Var = this.b.e.U;
        if (nx0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = nx0.U0;
            nx0Var.E(parse, null, !nx0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
