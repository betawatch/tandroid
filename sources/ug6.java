// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ug6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;

    public /* synthetic */ ug6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.u();
                ex7.f(wg6Var.e).k(ex7.H2, Long.valueOf(wg6Var.s.id));
                wg6Var.E(true);
                break;
            case 1:
                wg6Var.A();
                break;
            case 2:
                wg6Var.B();
                break;
            case 3:
                ex7.f(wg6Var.e).k(ex7.H2, Long.valueOf(wg6Var.j()));
                break;
            case 4:
            case 7:
                wg6Var.G();
                break;
            case 5:
                wg6Var.B();
                break;
            case 6:
                if (!wg6Var.w) {
                    wg6Var.x();
                    break;
                }
                break;
            case 8:
                wg6Var.A();
                break;
            default:
                wg6Var.f();
                break;
        }
    }
}
