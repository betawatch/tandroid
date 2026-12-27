// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class um6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm6 b;

    public /* synthetic */ um6(wm6 wm6Var, byte b) {
        this.a = b;
        this.b = wm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wm6 wm6Var = this.b;
        switch (b) {
            case 0:
                wm6Var.u();
                q28.f(wm6Var.e).k(q28.H2, Long.valueOf(wm6Var.s.id));
                wm6Var.E(true);
                break;
            case 1:
                wm6Var.A();
                break;
            case 2:
                wm6Var.B();
                break;
            case 3:
                q28.f(wm6Var.e).k(q28.H2, Long.valueOf(wm6Var.j()));
                break;
            case 4:
            case 7:
                wm6Var.G();
                break;
            case 5:
                wm6Var.B();
                break;
            case 6:
                if (!wm6Var.w) {
                    wm6Var.x();
                    break;
                }
                break;
            case 8:
                wm6Var.A();
                break;
            default:
                wm6Var.f();
                break;
        }
    }
}
