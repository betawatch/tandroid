// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd6 b;

    public /* synthetic */ ad6(cd6 cd6Var, byte b) {
        this.a = b;
        this.b = cd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cd6 cd6Var = this.b;
        switch (b) {
            case 0:
                cd6Var.u();
                or7.f(cd6Var.e).k(or7.F2, Long.valueOf(cd6Var.s.id));
                cd6Var.E(true);
                break;
            case 1:
                cd6Var.A();
                break;
            case 2:
                cd6Var.B();
                break;
            case 3:
                or7.f(cd6Var.e).k(or7.F2, Long.valueOf(cd6Var.j()));
                break;
            case 4:
            case 7:
                cd6Var.G();
                break;
            case 5:
                cd6Var.B();
                break;
            case 6:
                if (!cd6Var.w) {
                    cd6Var.x();
                    break;
                }
                break;
            case 8:
                cd6Var.A();
                break;
            default:
                cd6Var.f();
                break;
        }
    }
}
