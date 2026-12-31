// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class fw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw0 b;

    public /* synthetic */ fw0(gw0 gw0Var, byte b) {
        this.a = b;
        this.b = gw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw0 gw0Var = this.b;
        switch (b) {
            case 0:
                sw0 sw0Var = gw0Var.e;
                ww0 ww0Var = sw0Var.U;
                if (ww0Var != null) {
                    sw0Var.h = false;
                    ww0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                ww0 ww0Var2 = gw0Var.e.U;
                if (ww0Var2 != null) {
                    ww0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                j4h.u(gw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
