// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id6 b;

    public /* synthetic */ gd6(id6 id6Var, byte b) {
        this.a = b;
        this.b = id6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id6 id6Var = this.b;
        switch (b) {
            case 0:
                id6Var.u();
                ws7.f(id6Var.e).k(ws7.H2, Long.valueOf(id6Var.s.id));
                id6Var.E(true);
                break;
            case 1:
                id6Var.A();
                break;
            case 2:
                id6Var.B();
                break;
            case 3:
                ws7.f(id6Var.e).k(ws7.H2, Long.valueOf(id6Var.j()));
                break;
            case 4:
                if (!id6Var.w) {
                    id6Var.x();
                    break;
                }
                break;
            case 5:
            case 7:
                id6Var.G();
                break;
            case 6:
                id6Var.A();
                break;
            case 8:
                id6Var.B();
                break;
            default:
                id6Var.f();
                break;
        }
    }
}
