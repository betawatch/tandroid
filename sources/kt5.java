// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt5 b;

    public /* synthetic */ kt5(nt5 nt5Var, byte b) {
        this.a = b;
        this.b = nt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt5 nt5Var = this.b;
        switch (b) {
            case 0:
                st5 st5Var = nt5Var.h;
                ThreadLocal threadLocal = st5.I;
                st5Var.R(true);
                break;
            case 1:
                nt5Var.h.u.remove(nt5Var.a.e);
                bm.f3(new kt5(nt5Var, (byte) 3));
                break;
            case 2:
                st5 st5Var2 = nt5Var.h;
                ThreadLocal threadLocal2 = st5.I;
                st5Var2.R(true);
                break;
            default:
                gt5 gt5Var = nt5Var.a;
                sv7.f(gt5Var.o).k(sv7.b2, gt5Var.e, 1);
                break;
        }
    }
}
