// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                ds7.f(le2Var.C.a).k(ds7.v2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                le2Var.E = false;
                le2Var.d();
                ds7.f(le2Var.C.a).k(ds7.B2, new Object[0]);
                break;
            case 2:
            default:
                le2Var.e();
                break;
        }
    }
}
