// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue2 b;

    public /* synthetic */ oe2(ue2 ue2Var, byte b) {
        this.a = b;
        this.b = ue2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ue2 ue2Var = this.b;
        switch (b) {
            case 0:
                dv7.f(ue2Var.C.a).k(dv7.x2, Long.valueOf(ue2Var.c), Long.valueOf(ue2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                ue2Var.E = false;
                ue2Var.d();
                dv7.f(ue2Var.C.a).k(dv7.D2, new Object[0]);
                break;
            case 2:
            default:
                ue2Var.e();
                break;
        }
    }
}
