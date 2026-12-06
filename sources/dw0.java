// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                uw0 uw0Var = qw0Var.R;
                if (uw0Var != null) {
                    qw0Var.h = false;
                    uw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                uw0 uw0Var2 = ew0Var.e.R;
                if (uw0Var2 != null) {
                    uw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                q11.u(ew0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
