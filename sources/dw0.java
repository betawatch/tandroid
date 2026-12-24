// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ew0 b;

    public /* synthetic */ dw0(ew0 ew0Var, byte b) {
        this.a = b;
        this.b = ew0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ew0 ew0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = ew0Var.e;
                vw0 vw0Var = qw0Var.R;
                if (vw0Var != null) {
                    qw0Var.h = false;
                    vw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                vw0 vw0Var2 = ew0Var.e.R;
                if (vw0Var2 != null) {
                    vw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                s11.u(ew0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
