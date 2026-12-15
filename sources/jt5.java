// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt5 b;

    public /* synthetic */ jt5(mt5 mt5Var, byte b) {
        this.a = b;
        this.b = mt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt5 mt5Var = this.b;
        switch (b) {
            case 0:
                rt5 rt5Var = mt5Var.h;
                ThreadLocal threadLocal = rt5.I;
                rt5Var.R(true);
                break;
            case 1:
                mt5Var.h.u.remove(mt5Var.a.e);
                bm.f3(new jt5(mt5Var, (byte) 3));
                break;
            case 2:
                rt5 rt5Var2 = mt5Var.h;
                ThreadLocal threadLocal2 = rt5.I;
                rt5Var2.R(true);
                break;
            default:
                ft5 ft5Var = mt5Var.a;
                rv7.f(ft5Var.o).k(rv7.b2, ft5Var.e, 1);
                break;
        }
    }
}
