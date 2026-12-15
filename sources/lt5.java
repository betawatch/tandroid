// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ lt5(nt5 nt5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = nt5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        nt5 nt5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                nt5Var.h.u.remove(nt5Var.a.e);
                bm.f3(new lt5(nt5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                gt5 gt5Var = nt5Var.a;
                if (!booleanValue) {
                    sv7.f(gt5Var.o).k(sv7.b2, gt5Var.e, 2);
                    break;
                } else {
                    sv7.f(gt5Var.o).k(sv7.a2, gt5Var.e, gt5Var.p);
                    break;
                }
        }
    }
}
