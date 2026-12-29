// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut5 b;

    public /* synthetic */ rt5(ut5 ut5Var, byte b) {
        this.a = b;
        this.b = ut5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                zt5 zt5Var = ut5Var.h;
                ThreadLocal threadLocal = zt5.I;
                zt5Var.R(true);
                break;
            case 1:
                ut5Var.h.u.remove(ut5Var.a.e);
                nm.h3(new rt5(ut5Var, (byte) 3));
                break;
            case 2:
                zt5 zt5Var2 = ut5Var.h;
                ThreadLocal threadLocal2 = zt5.I;
                zt5Var2.R(true);
                break;
            default:
                nt5 nt5Var = ut5Var.a;
                ex7.f(nt5Var.o).k(ex7.b2, nt5Var.e, 1);
                break;
        }
    }
}
