// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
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
                uv7.f(sg6Var.e).k(uv7.H2, Long.valueOf(sg6Var.s.id));
                sg6Var.E(true);
                break;
            case 1:
                sg6Var.A();
                break;
            case 2:
                sg6Var.B();
                break;
            case 3:
                uv7.f(sg6Var.e).k(uv7.H2, Long.valueOf(sg6Var.j()));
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
