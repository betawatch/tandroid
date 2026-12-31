// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ow0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ pw0 b;

    public ow0(pw0 pw0Var, WebView webView) {
        this.b = pw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        sw0 sw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            sw0Var.b(sb.toString());
        } else {
            sw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!pm.O1(sw0Var.getContext())) {
                return true;
            }
            Context context = sw0Var.getContext();
            ww0 ww0Var = sw0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ww0Var == null ? null : ww0Var.e, context);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = rf6.M0(2131752027, null);
            bfVar.X = pm.S2(rf6.M0(2131752028, null), -1, 0, new ct0(this, (byte) 5), null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            bfVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            qe4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ww0 ww0Var = this.b.e.U;
        if (ww0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = ww0.U0;
            ww0Var.E(parse, null, !ww0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
