// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class te2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze2 b;

    public /* synthetic */ te2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                uv7.f(ze2Var.C.a).k(uv7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ze2Var.E = false;
                ze2Var.d();
                uv7.f(ze2Var.C.a).k(uv7.D2, new Object[0]);
                break;
            case 2:
            default:
                ze2Var.e();
                break;
        }
    }
}
