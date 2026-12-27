// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz5 b;

    public /* synthetic */ fz5(iz5 iz5Var, byte b) {
        this.a = b;
        this.b = iz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz5 iz5Var = this.b;
        switch (b) {
            case 0:
                nz5 nz5Var = iz5Var.h;
                ThreadLocal threadLocal = nz5.I;
                nz5Var.R(true);
                break;
            case 1:
                iz5Var.h.u.remove(iz5Var.a.e);
                an.h3(new fz5(iz5Var, (byte) 3));
                break;
            case 2:
                nz5 nz5Var2 = iz5Var.h;
                ThreadLocal threadLocal2 = nz5.I;
                nz5Var2.R(true);
                break;
            default:
                bz5 bz5Var = iz5Var.a;
                e38.f(bz5Var.o).k(e38.b2, bz5Var.e, 1);
                break;
        }
    }
}
