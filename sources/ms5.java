// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ms5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps5 b;

    public /* synthetic */ ms5(ps5 ps5Var, byte b) {
        this.a = b;
        this.b = ps5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ps5 ps5Var = this.b;
        switch (b) {
            case 0:
                us5 us5Var = ps5Var.h;
                ThreadLocal threadLocal = us5.I;
                us5Var.R(true);
                break;
            case 1:
                ps5Var.h.u.remove(ps5Var.a.e);
                am.f3(new ms5(ps5Var, (byte) 3));
                break;
            case 2:
                us5 us5Var2 = ps5Var.h;
                ThreadLocal threadLocal2 = us5.I;
                us5Var2.R(true);
                break;
            default:
                is5 is5Var = ps5Var.a;
                ru7.f(is5Var.o).k(ru7.b2, is5Var.e, 1);
                break;
        }
    }
}
