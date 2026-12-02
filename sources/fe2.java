// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
