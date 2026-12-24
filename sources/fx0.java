// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by0 b;

    public /* synthetic */ fx0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                qw0 webView = by0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                by0Var.w();
                break;
        }
    }
}
