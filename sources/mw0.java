// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mw0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix0 b;

    public /* synthetic */ mw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                yv0 webView = ix0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                ix0Var.w();
                break;
        }
    }
}
