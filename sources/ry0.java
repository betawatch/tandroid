// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ ry0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                cy0 webView = nz0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                nz0Var.w();
                break;
        }
    }
}
