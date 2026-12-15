// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ kt5(mt5 mt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = mt5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        mt5 mt5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                mt5Var.h.u.remove(mt5Var.a.e);
                bm.f3(new kt5(mt5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                ft5 ft5Var = mt5Var.a;
                if (!booleanValue) {
                    rv7.f(ft5Var.o).k(rv7.b2, ft5Var.e, 2);
                    break;
                } else {
                    rv7.f(ft5Var.o).k(rv7.a2, ft5Var.e, ft5Var.p);
                    break;
                }
        }
    }
}
