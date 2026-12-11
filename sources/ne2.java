// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ne2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;

    public /* synthetic */ ne2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                ru7.f(te2Var.C.a).k(ru7.x2, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                te2Var.E = false;
                te2Var.d();
                ru7.f(te2Var.C.a).k(ru7.D2, new Object[0]);
                break;
            case 2:
            default:
                te2Var.e();
                break;
        }
    }
}
