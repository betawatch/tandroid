// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jv0 extends WebViewClient {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ kv0 b;

    public jv0(kv0 kv0Var, WebView webView) {
        this.b = kv0Var;
        this.a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        nv0 nv0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            nv0Var.b(sb.toString());
        } else {
            nv0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!hl.L1(nv0Var.getContext())) {
                return true;
            }
            Context context = nv0Var.getContext();
            rv0 rv0Var = nv0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rv0Var == null ? null : rv0Var.e, context);
            id idVar = alertDialog$Builder.a;
            idVar.S = xd6.M0(2131752061, null);
            idVar.U = hl.O2(xd6.M0(2131752062, null), -1, 0, new fv0(this, (byte) 1), null);
            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
            idVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ed4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        rv0 rv0Var = this.b.e.R;
        if (rv0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = rv0.R0;
            rv0Var.E(parse, null, !rv0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
