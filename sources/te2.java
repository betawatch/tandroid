// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class te2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze2 b;

    public /* synthetic */ te2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                ov7.f(ze2Var.C.a).k(ov7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ze2Var.E = false;
                ze2Var.d();
                ov7.f(ze2Var.C.a).k(ov7.D2, new Object[0]);
                break;
            case 2:
            default:
                ze2Var.e();
                break;
        }
    }
}
