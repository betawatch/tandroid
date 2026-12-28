// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ rx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                cx0 webView = ny0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                ny0Var.w();
                break;
        }
    }
}
