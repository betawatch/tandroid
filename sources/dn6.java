// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class dn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn6 b;

    public /* synthetic */ dn6(fn6 fn6Var, byte b) {
        this.a = b;
        this.b = fn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn6 fn6Var = this.b;
        switch (b) {
            case 0:
                fn6Var.u();
                j38.f(fn6Var.e).k(j38.H2, Long.valueOf(fn6Var.s.id));
                fn6Var.E(true);
                break;
            case 1:
                fn6Var.A();
                break;
            case 2:
                fn6Var.B();
                break;
            case 3:
                j38.f(fn6Var.e).k(j38.H2, Long.valueOf(fn6Var.j()));
                break;
            case 4:
            case 7:
                fn6Var.G();
                break;
            case 5:
                fn6Var.B();
                break;
            case 6:
                if (!fn6Var.w) {
                    fn6Var.x();
                    break;
                }
                break;
            case 8:
                fn6Var.A();
                break;
            default:
                fn6Var.f();
                break;
        }
    }
}
