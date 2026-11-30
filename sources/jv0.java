// default package

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
            if (!gl.L1(nv0Var.getContext())) {
                return true;
            }
            Context context = nv0Var.getContext();
            rv0 rv0Var = nv0Var.R;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rv0Var == null ? null : rv0Var.e, context);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = sc6.M0(2131752061, null);
            hdVar.U = gl.O2(sc6.M0(2131752062, null), -1, 0, new fv0(this, (byte) 1), null);
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            hdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            yc4.g(e, true);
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
