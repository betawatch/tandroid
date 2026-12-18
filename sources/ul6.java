// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ul6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl6 b;

    public /* synthetic */ ul6(wl6 wl6Var, byte b) {
        this.a = b;
        this.b = wl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl6 wl6Var = this.b;
        switch (b) {
            case 0:
                wl6Var.u();
                v18.f(wl6Var.e).k(v18.H2, Long.valueOf(wl6Var.s.id));
                wl6Var.E(true);
                break;
            case 1:
                wl6Var.A();
                break;
            case 2:
                wl6Var.B();
                break;
            case 3:
                v18.f(wl6Var.e).k(v18.H2, Long.valueOf(wl6Var.j()));
                break;
            case 4:
            case 7:
                wl6Var.G();
                break;
            case 5:
                wl6Var.B();
                break;
            case 6:
                if (!wl6Var.w) {
                    wl6Var.x();
                    break;
                }
                break;
            case 8:
                wl6Var.A();
                break;
            default:
                wl6Var.f();
                break;
        }
    }
}
