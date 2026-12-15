// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class nt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ nt5(pt5 pt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = pt5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        pt5 pt5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                pt5Var.h.u.remove(pt5Var.a.e);
                bm.f3(new nt5(pt5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                it5 it5Var = pt5Var.a;
                if (!booleanValue) {
                    uv7.f(it5Var.o).k(uv7.b2, it5Var.e, 2);
                    break;
                } else {
                    uv7.f(it5Var.o).k(uv7.a2, it5Var.e, it5Var.p);
                    break;
                }
        }
    }
}
