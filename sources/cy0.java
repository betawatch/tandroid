// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cy0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ dy0 b;

    public cy0(dy0 dy0Var, WebView webView) {
        this.b = dy0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        gy0 gy0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            gy0Var.b(sb.toString());
        } else {
            gy0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!cn.O1(gy0Var.getContext())) {
                return true;
            }
            Context context = gy0Var.getContext();
            ly0 ly0Var = gy0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ly0Var == null ? null : ly0Var.e, context);
            ef efVar = alertDialog$Builder.a;
            efVar.V = uo6.M0(2131752027, null);
            efVar.X = cn.R2(uo6.M0(2131752028, null), -1, 0, new pu0(this, (byte) 5), null);
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            efVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            rk4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ly0 ly0Var = this.b.e.U;
        if (ly0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = ly0.U0;
            ly0Var.E(parse, null, !ly0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
