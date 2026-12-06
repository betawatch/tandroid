// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class le6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne6 b;

    public /* synthetic */ le6(ne6 ne6Var, byte b) {
        this.a = b;
        this.b = ne6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ne6 ne6Var = this.b;
        switch (b) {
            case 0:
                ne6Var.u();
                yt7.f(ne6Var.e).k(yt7.H2, Long.valueOf(ne6Var.s.id));
                ne6Var.E(true);
                break;
            case 1:
                ne6Var.A();
                break;
            case 2:
                ne6Var.B();
                break;
            case 3:
                yt7.f(ne6Var.e).k(yt7.H2, Long.valueOf(ne6Var.j()));
                break;
            case 4:
            case 7:
                ne6Var.G();
                break;
            case 5:
                ne6Var.B();
                break;
            case 6:
                if (!ne6Var.w) {
                    ne6Var.x();
                    break;
                }
                break;
            case 8:
                ne6Var.A();
                break;
            default:
                ne6Var.f();
                break;
        }
    }
}
