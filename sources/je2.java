// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe2 b;

    public /* synthetic */ je2(oe2 oe2Var, byte b) {
        this.a = b;
        this.b = oe2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oe2 oe2Var = this.b;
        switch (b) {
            case 0:
                ex7.f(oe2Var.C.a).k(ex7.x2, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                oe2Var.E = false;
                oe2Var.d();
                ex7.f(oe2Var.C.a).k(ex7.D2, new Object[0]);
                break;
            case 2:
            default:
                oe2Var.e();
                break;
        }
    }
}
