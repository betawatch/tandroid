// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ux0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ ux0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                hy0 hy0Var = vx0Var.e;
                my0 my0Var = hy0Var.U;
                if (my0Var != null) {
                    hy0Var.h = false;
                    my0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                my0 my0Var2 = vx0Var.e.U;
                if (my0Var2 != null) {
                    my0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                m31.u(vx0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
