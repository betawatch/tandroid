// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg2 b;

    public /* synthetic */ qg2(wg2 wg2Var, byte b) {
        this.a = b;
        this.b = wg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wg2 wg2Var = this.b;
        switch (b) {
            case 0:
                e38.f(wg2Var.C.a).k(e38.x2, Long.valueOf(wg2Var.c), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                wg2Var.E = false;
                wg2Var.d();
                e38.f(wg2Var.C.a).k(e38.D2, new Object[0]);
                break;
            case 2:
            default:
                wg2Var.e();
                break;
        }
    }
}
