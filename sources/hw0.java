// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw0 b;

    public /* synthetic */ hw0(iw0 iw0Var, byte b) {
        this.a = b;
        this.b = iw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iw0 iw0Var = this.b;
        switch (b) {
            case 0:
                uw0 uw0Var = iw0Var.e;
                zw0 zw0Var = uw0Var.R;
                if (zw0Var != null) {
                    uw0Var.h = false;
                    zw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                zw0 zw0Var2 = iw0Var.e.R;
                if (zw0Var2 != null) {
                    zw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                v11.u(iw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
