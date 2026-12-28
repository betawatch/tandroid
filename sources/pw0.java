// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw0 b;

    public /* synthetic */ pw0(qw0 qw0Var, byte b) {
        this.a = b;
        this.b = qw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qw0 qw0Var = this.b;
        switch (b) {
            case 0:
                cx0 cx0Var = qw0Var.e;
                hx0 hx0Var = cx0Var.U;
                if (hx0Var != null) {
                    cx0Var.h = false;
                    hx0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                hx0 hx0Var2 = qw0Var.e.U;
                if (hx0Var2 != null) {
                    hx0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                e21.u(qw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
