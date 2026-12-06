// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
            if (!ul.M1(qw0Var.getContext())) {
                return true;
            }
            Context context = qw0Var.getContext();
            uw0 uw0Var = qw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uw0Var == null ? null : uw0Var.e, context);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = fg6.M0(2131752062, null);
            wdVar.U = ul.P2(fg6.M0(2131752063, null), -1, 0, new ys0(this, (byte) 3), null);
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            wdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            if4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        uw0 uw0Var = this.b.e.R;
        if (uw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = uw0.R0;
            uw0Var.E(parse, null, !uw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
