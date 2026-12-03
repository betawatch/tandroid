// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                es7.f(le2Var.C.a).k(es7.v2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                le2Var.E = false;
                le2Var.d();
                es7.f(le2Var.C.a).k(es7.B2, new Object[0]);
                break;
            case 2:
            default:
                le2Var.e();
                break;
        }
    }
}
