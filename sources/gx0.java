// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy0 b;

    public /* synthetic */ gx0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                sw0 webView = cy0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                cy0Var.w();
                break;
        }
    }
}
