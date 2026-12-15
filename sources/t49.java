// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;

    public /* synthetic */ t49(x49 x49Var, byte b) {
        this.a = b;
        this.b = x49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                if (!x49Var.T && !x49Var.S) {
                    x49Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!x49Var.T && !x49Var.S) {
                    em0.d(x49Var.F, x49Var.h);
                    x49Var.G.d();
                    u1d u1dVar = x49Var.r;
                    t49 t49Var = new t49(x49Var, (byte) 0);
                    o1d o1dVar = u1dVar.E;
                    if (o1dVar == null) {
                        t49Var.run();
                        break;
                    } else if (o1dVar.b == null) {
                        o1dVar.d = t49Var;
                        break;
                    } else {
                        t49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
