// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jx0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ jx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                uw0 webView = fy0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                fy0Var.w();
                break;
        }
    }
}
