// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ pg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                q28.f(vg2Var.C.a).k(q28.x2, Long.valueOf(vg2Var.c), Long.valueOf(vg2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                vg2Var.E = false;
                vg2Var.d();
                q28.f(vg2Var.C.a).k(q28.D2, new Object[0]);
                break;
            case 2:
            default:
                vg2Var.e();
                break;
        }
    }
}
