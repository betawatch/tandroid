// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux0 b;

    public /* synthetic */ tx0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                gy0 gy0Var = ux0Var.e;
                ly0 ly0Var = gy0Var.U;
                if (ly0Var != null) {
                    gy0Var.h = false;
                    ly0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                ly0 ly0Var2 = ux0Var.e.U;
                if (ly0Var2 != null) {
                    ly0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                k31.u(ux0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
