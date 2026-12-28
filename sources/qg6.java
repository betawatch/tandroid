// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg6 b;

    public /* synthetic */ qg6(sg6 sg6Var, byte b) {
        this.a = b;
        this.b = sg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sg6 sg6Var = this.b;
        switch (b) {
            case 0:
                sg6Var.u();
                yv7.f(sg6Var.e).k(yv7.H2, Long.valueOf(sg6Var.s.id));
                sg6Var.E(true);
                break;
            case 1:
                sg6Var.A();
                break;
            case 2:
                sg6Var.B();
                break;
            case 3:
                yv7.f(sg6Var.e).k(yv7.H2, Long.valueOf(sg6Var.j()));
                break;
            case 4:
            case 7:
                sg6Var.G();
                break;
            case 5:
                sg6Var.B();
                break;
            case 6:
                if (!sg6Var.w) {
                    sg6Var.x();
                    break;
                }
                break;
            case 8:
                sg6Var.A();
                break;
            default:
                sg6Var.f();
                break;
        }
    }
}
