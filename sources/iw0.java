// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class iw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ jw0 b;

    public iw0(jw0 jw0Var, WebView webView) {
        this.b = jw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        mw0 mw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            mw0Var.b(sb.toString());
        } else {
            mw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!hm.K1(mw0Var.getContext())) {
                return true;
            }
            Context context = mw0Var.getContext();
            qw0 qw0Var = mw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qw0Var == null ? null : qw0Var.e, context);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = nd6.M0(2131752037, null);
            ieVar.U = hm.N2(nd6.M0(2131752038, null), -1, 0, new vs0(this, (byte) 3), null);
            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
            ieVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            fd4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        qw0 qw0Var = this.b.e.R;
        if (qw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = qw0.R0;
            qw0Var.E(parse, null, !qw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
