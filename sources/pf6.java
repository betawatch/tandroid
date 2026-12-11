// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;

    public /* synthetic */ pf6(rf6 rf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6Var.u();
                ru7.f(rf6Var.e).k(ru7.H2, Long.valueOf(rf6Var.s.id));
                rf6Var.E(true);
                break;
            case 1:
                rf6Var.A();
                break;
            case 2:
                rf6Var.B();
                break;
            case 3:
                ru7.f(rf6Var.e).k(ru7.H2, Long.valueOf(rf6Var.j()));
                break;
            case 4:
            case 7:
                rf6Var.G();
                break;
            case 5:
                rf6Var.B();
                break;
            case 6:
                if (!rf6Var.w) {
                    rf6Var.x();
                    break;
                }
                break;
            case 8:
                rf6Var.A();
                break;
            default:
                rf6Var.f();
                break;
        }
    }
}
