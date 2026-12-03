// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class hw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ iw0 b;

    public hw0(iw0 iw0Var, WebView webView) {
        this.b = iw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        lw0 lw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            lw0Var.b(sb.toString());
        } else {
            lw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!pl.M1(lw0Var.getContext())) {
                return true;
            }
            Context context = lw0Var.getContext();
            pw0 pw0Var = lw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pw0Var == null ? null : pw0Var.e, context);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = qf6.M0(2131752061, null);
            qdVar.U = pl.P2(qf6.M0(2131752062, null), -1, 0, new ts0(this, (byte) 3), null);
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            qdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ve4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        pw0 pw0Var = this.b.e.R;
        if (pw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = pw0.R0;
            pw0Var.E(parse, null, !pw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
