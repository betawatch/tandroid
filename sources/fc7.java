// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc7 b;

    public /* synthetic */ fc7(vc7 vc7Var, byte b) {
        this.a = b;
        this.b = vc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        vc7 vc7Var = this.b;
        switch (b) {
            case 0:
                vc7Var.l();
                break;
            case 1:
                vc7Var.getClass();
                oxa.f(false);
                oxa oxaVar = vc7Var.l0;
                if (oxaVar != null) {
                    oxaVar.b(vc7Var.I);
                }
                nm.h3(new fc7(vc7Var, b2));
                break;
            case 2:
                oxa.f(false);
                oxa oxaVar2 = vc7Var.l0;
                if (oxaVar2 != null) {
                    oxaVar2.b(vc7Var.I);
                }
                nm.h3(new fc7(vc7Var, (byte) 3));
                break;
            default:
                vc7Var.k();
                break;
        }
    }
}
