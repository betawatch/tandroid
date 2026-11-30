// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc6 b;

    public /* synthetic */ dc6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                fc6Var.u();
                lq7.f(fc6Var.e).k(lq7.F2, Long.valueOf(fc6Var.s.id));
                fc6Var.E(true);
                break;
            case 1:
                fc6Var.A();
                break;
            case 2:
                fc6Var.B();
                break;
            case 3:
                lq7.f(fc6Var.e).k(lq7.F2, Long.valueOf(fc6Var.j()));
                break;
            case 4:
            case 7:
                fc6Var.G();
                break;
            case 5:
                fc6Var.B();
                break;
            case 6:
                if (!fc6Var.w) {
                    fc6Var.x();
                    break;
                }
                break;
            case 8:
                fc6Var.A();
                break;
            default:
                fc6Var.f();
                break;
        }
    }
}
