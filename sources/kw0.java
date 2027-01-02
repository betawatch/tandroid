// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ lw0 b;

    public kw0(lw0 lw0Var, WebView webView) {
        this.b = lw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        ow0 ow0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            ow0Var.b(sb.toString());
        } else {
            ow0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!pm.O1(ow0Var.getContext())) {
                return true;
            }
            Context context = ow0Var.getContext();
            sw0 sw0Var = ow0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sw0Var == null ? null : sw0Var.e, context);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = md6.M0(2131752027, null);
            bfVar.X = pm.S2(md6.M0(2131752028, null), -1, 0, new zs0(this, (byte) 5), null);
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            bfVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            xc4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        sw0 sw0Var = this.b.e.U;
        if (sw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = sw0.U0;
            sw0Var.E(parse, null, !sw0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
