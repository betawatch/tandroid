// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me2 b;

    public /* synthetic */ ge2(me2 me2Var, byte b) {
        this.a = b;
        this.b = me2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        me2 me2Var = this.b;
        switch (b) {
            case 0:
                es7.f(me2Var.C.a).k(es7.v2, Long.valueOf(me2Var.c), Long.valueOf(me2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                me2Var.E = false;
                me2Var.d();
                es7.f(me2Var.C.a).k(es7.B2, new Object[0]);
                break;
            case 2:
            default:
                me2Var.e();
                break;
        }
    }
}
