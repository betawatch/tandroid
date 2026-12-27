// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class px0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx0 b;

    public /* synthetic */ px0(qx0 qx0Var, byte b) {
        this.a = b;
        this.b = qx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx0 qx0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = qx0Var.e;
                hy0 hy0Var = cy0Var.U;
                if (hy0Var != null) {
                    cy0Var.h = false;
                    hy0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                hy0 hy0Var2 = qx0Var.e.U;
                if (hy0Var2 != null) {
                    hy0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                f31.u(qx0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
