// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt1 b;

    public /* synthetic */ lt1(mt1 mt1Var, byte b) {
        this.a = b;
        this.b = mt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt1 mt1Var = this.b;
        switch (b) {
            case 0:
                rs1 rs1Var = mt1Var.L.e0;
                if (rs1Var != null) {
                    rs1Var.X0 = false;
                    oz1 oz1Var = rs1Var.Y0;
                    if (oz1Var != null) {
                        oz1Var.s(false);
                        break;
                    }
                }
                break;
            default:
                rs1 rs1Var2 = mt1Var.L.e0;
                if (rs1Var2 != null) {
                    rs1Var2.u1();
                    break;
                }
                break;
        }
    }
}
