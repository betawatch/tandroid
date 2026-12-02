// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;

    public /* synthetic */ sd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                or7.f(yd2Var.C.a).k(or7.v2, Long.valueOf(yd2Var.c), Long.valueOf(yd2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                yd2Var.E = false;
                yd2Var.d();
                or7.f(yd2Var.C.a).k(or7.B2, new Object[0]);
                break;
            case 2:
            default:
                yd2Var.e();
                break;
        }
    }
}
