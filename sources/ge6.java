// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie6 b;

    public /* synthetic */ ge6(ie6 ie6Var, byte b) {
        this.a = b;
        this.b = ie6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie6 ie6Var = this.b;
        switch (b) {
            case 0:
                ie6Var.u();
                rt7.f(ie6Var.e).k(rt7.H2, Long.valueOf(ie6Var.s.id));
                ie6Var.E(true);
                break;
            case 1:
                ie6Var.A();
                break;
            case 2:
                ie6Var.B();
                break;
            case 3:
                rt7.f(ie6Var.e).k(rt7.H2, Long.valueOf(ie6Var.j()));
                break;
            case 4:
            case 7:
                ie6Var.G();
                break;
            case 5:
                ie6Var.B();
                break;
            case 6:
                if (!ie6Var.w) {
                    ie6Var.x();
                    break;
                }
                break;
            case 8:
                ie6Var.A();
                break;
            default:
                ie6Var.f();
                break;
        }
    }
}
