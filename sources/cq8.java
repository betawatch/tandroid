// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq8 b;

    public /* synthetic */ cq8(kq8 kq8Var, boolean z) {
        this.a = (byte) 0;
        this.b = kq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq8 kq8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new cq8(kq8Var, (byte) 3));
                vd2 vd2Var = kq8Var.M;
                if (vd2Var != null) {
                    vd2Var.setVisibility(0);
                    vd2 vd2Var2 = kq8Var.M;
                    vd2Var2.f6 = null;
                    vd2Var2.invalidate();
                }
                dv1 dv1Var = kq8Var.f0;
                if (dv1Var != null) {
                    bm.f3(dv1Var);
                    kq8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                kq8Var.b(false);
                break;
            case 2:
                kq8Var.b(false);
                break;
            default:
                kq8Var.c();
                break;
        }
    }

    public /* synthetic */ cq8(kq8 kq8Var, byte b) {
        this.a = b;
        this.b = kq8Var;
    }
}
