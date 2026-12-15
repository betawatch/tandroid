// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt5 b;

    public /* synthetic */ ht5(kt5 kt5Var, byte b) {
        this.a = b;
        this.b = kt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt5 kt5Var = this.b;
        switch (b) {
            case 0:
                pt5 pt5Var = kt5Var.h;
                ThreadLocal threadLocal = pt5.I;
                pt5Var.R(true);
                break;
            case 1:
                kt5Var.h.u.remove(kt5Var.a.e);
                bm.f3(new ht5(kt5Var, (byte) 3));
                break;
            case 2:
                pt5 pt5Var2 = kt5Var.h;
                ThreadLocal threadLocal2 = pt5.I;
                pt5Var2.R(true);
                break;
            default:
                dt5 dt5Var = kt5Var.a;
                ov7.f(dt5Var.o).k(ov7.b2, dt5Var.e, 1);
                break;
        }
    }
}
