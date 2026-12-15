// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class it5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ it5(kt5 kt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = kt5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        kt5 kt5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                kt5Var.h.u.remove(kt5Var.a.e);
                bm.f3(new it5(kt5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                dt5 dt5Var = kt5Var.a;
                if (!booleanValue) {
                    ov7.f(dt5Var.o).k(ov7.b2, dt5Var.e, 2);
                    break;
                } else {
                    ov7.f(dt5Var.o).k(ov7.a2, dt5Var.e, dt5Var.p);
                    break;
                }
        }
    }
}
