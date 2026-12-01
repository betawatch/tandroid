// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class uv0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ vv0 b;

    public uv0(vv0 vv0Var, WebView webView) {
        this.b = vv0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        yv0 yv0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            yv0Var.b(sb.toString());
        } else {
            yv0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!gl.L1(yv0Var.getContext())) {
                return true;
            }
            Context context = yv0Var.getContext();
            cw0 cw0Var = yv0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw0Var == null ? null : cw0Var.e, context);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = ue6.M0(2131752061, null);
            hdVar.U = gl.O2(ue6.M0(2131752062, null), -1, 0, new gs0(this, (byte) 3), null);
            alertDialog$Builder.j(ue6.M0(2131747548, null), null);
            hdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            zd4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        cw0 cw0Var = this.b.e.R;
        if (cw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = cw0.R0;
            cw0Var.E(parse, null, !cw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
