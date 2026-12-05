// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le2 b;

    public /* synthetic */ fe2(le2 le2Var, byte b) {
        this.a = b;
        this.b = le2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        le2 le2Var = this.b;
        switch (b) {
            case 0:
                rt7.f(le2Var.C.a).k(rt7.x2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                le2Var.E = false;
                le2Var.d();
                rt7.f(le2Var.C.a).k(rt7.D2, new Object[0]);
                break;
            case 2:
            default:
                le2Var.e();
                break;
        }
    }
}
