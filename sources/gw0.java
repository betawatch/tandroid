// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class gw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ hw0 b;

    public gw0(hw0 hw0Var, WebView webView) {
        this.b = hw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        kw0 kw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            kw0Var.b(sb.toString());
        } else {
            kw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!ol.L1(kw0Var.getContext())) {
                return true;
            }
            Context context = kw0Var.getContext();
            ow0 ow0Var = kw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ow0Var == null ? null : ow0Var.e, context);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = pf6.M0(2131752061, null);
            pdVar.U = ol.O2(pf6.M0(2131752062, null), -1, 0, new ss0(this, (byte) 3), null);
            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
            pdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ve4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ow0 ow0Var = this.b.e.R;
        if (ow0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = ow0.R0;
            ow0Var.E(parse, null, !ow0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
