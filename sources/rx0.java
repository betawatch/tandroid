// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                dx0 webView = ny0Var.H.getWebView();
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
