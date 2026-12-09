// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf6 b;

    public /* synthetic */ qf6(sf6 sf6Var, byte b) {
        this.a = b;
        this.b = sf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sf6 sf6Var = this.b;
        switch (b) {
            case 0:
                sf6Var.u();
                dv7.f(sf6Var.e).k(dv7.H2, Long.valueOf(sf6Var.s.id));
                sf6Var.E(true);
                break;
            case 1:
                sf6Var.A();
                break;
            case 2:
                sf6Var.B();
                break;
            case 3:
                dv7.f(sf6Var.e).k(dv7.H2, Long.valueOf(sf6Var.j()));
                break;
            case 4:
            case 7:
                sf6Var.G();
                break;
            case 5:
                sf6Var.B();
                break;
            case 6:
                if (!sf6Var.w) {
                    sf6Var.x();
                    break;
                }
                break;
            case 8:
                sf6Var.A();
                break;
            default:
                sf6Var.f();
                break;
        }
    }
}
