// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class rw0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ sw0 b;

    public rw0(sw0 sw0Var, WebView webView) {
        this.b = sw0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        vw0 vw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            vw0Var.b(sb.toString());
        } else {
            vw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!bm.N1(vw0Var.getContext())) {
                return true;
            }
            Context context = vw0Var.getContext();
            zw0 zw0Var = vw0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw0Var == null ? null : zw0Var.e, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = kh6.M0(2131752062, null);
            deVar.U = bm.Q2(kh6.M0(2131752063, null), -1, 0, new ct0(this, (byte) 5), null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            mf4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        zw0 zw0Var = this.b.e.R;
        if (zw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = zw0.R0;
            zw0Var.E(parse, null, !zw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
