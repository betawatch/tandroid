// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt5 b;

    public /* synthetic */ mt5(pt5 pt5Var, byte b) {
        this.a = b;
        this.b = pt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pt5 pt5Var = this.b;
        switch (b) {
            case 0:
                ut5 ut5Var = pt5Var.h;
                ThreadLocal threadLocal = ut5.I;
                ut5Var.R(true);
                break;
            case 1:
                pt5Var.h.u.remove(pt5Var.a.e);
                bm.f3(new mt5(pt5Var, (byte) 3));
                break;
            case 2:
                ut5 ut5Var2 = pt5Var.h;
                ThreadLocal threadLocal2 = ut5.I;
                ut5Var2.R(true);
                break;
            default:
                it5 it5Var = pt5Var.a;
                uv7.f(it5Var.o).k(uv7.b2, it5Var.e, 1);
                break;
        }
    }
}
