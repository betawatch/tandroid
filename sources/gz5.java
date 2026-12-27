// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class gz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ gz5(iz5 iz5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = iz5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        iz5 iz5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                iz5Var.h.u.remove(iz5Var.a.e);
                an.h3(new gz5(iz5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                bz5 bz5Var = iz5Var.a;
                if (!booleanValue) {
                    e38.f(bz5Var.o).k(e38.b2, bz5Var.e, 2);
                    break;
                } else {
                    e38.f(bz5Var.o).k(e38.a2, bz5Var.e, bz5Var.p);
                    break;
                }
        }
    }
}
