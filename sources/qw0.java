// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw0 b;

    public /* synthetic */ qw0(rw0 rw0Var, byte b) {
        this.a = b;
        this.b = rw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rw0 rw0Var = this.b;
        switch (b) {
            case 0:
                dx0 dx0Var = rw0Var.e;
                hx0 hx0Var = dx0Var.U;
                if (hx0Var != null) {
                    dx0Var.h = false;
                    hx0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                hx0 hx0Var2 = rw0Var.e.U;
                if (hx0Var2 != null) {
                    hx0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                f21.u(rw0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
