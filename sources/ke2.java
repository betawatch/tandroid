// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ke2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe2 b;

    public /* synthetic */ ke2(qe2 qe2Var, byte b) {
        this.a = b;
        this.b = qe2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qe2 qe2Var = this.b;
        switch (b) {
            case 0:
                yt7.f(qe2Var.C.a).k(yt7.x2, Long.valueOf(qe2Var.c), Long.valueOf(qe2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                qe2Var.E = false;
                qe2Var.d();
                yt7.f(qe2Var.C.a).k(yt7.D2, new Object[0]);
                break;
            case 2:
            default:
                qe2Var.e();
                break;
        }
    }
}
