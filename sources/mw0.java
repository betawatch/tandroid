// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class mw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ nw0 b;

    public mw0(nw0 nw0Var, WebView webView) {
        this.b = nw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        qw0 qw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            qw0Var.b(sb.toString());
        } else {
            qw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!bm.O1(qw0Var.getContext())) {
                return true;
            }
            Context context = qw0Var.getContext();
            vw0 vw0Var = qw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vw0Var == null ? null : vw0Var.e, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = wi6.M0(2131752060, null);
            deVar.U = bm.R2(wi6.M0(2131752061, null), -1, 0, new ys0(this, (byte) 4), null);
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            zf4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        vw0 vw0Var = this.b.e.R;
        if (vw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = vw0.R0;
            vw0Var.E(parse, null, !vw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
