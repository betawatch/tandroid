// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r88 b;

    public /* synthetic */ i88(r88 r88Var, byte b) {
        this.a = b;
        this.b = r88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r88 r88Var = this.b;
        switch (b) {
            case 0:
                x88 x88Var = r88Var.x;
                s88 s88Var = x88Var.G1;
                if (s88Var != null) {
                    lfb lfbVar = ((cfb) s88Var).d;
                    lfbVar.Z0 = false;
                    lfbVar.U();
                }
                x88Var.c1(false);
                x88Var.X2 = true;
                x88Var.A0.E(true);
                break;
            case 1:
                x88 x88Var2 = r88Var.x;
                x88Var2.J3 = true;
                x88Var2.setActive(false);
                break;
            case 2:
                x88 x88Var3 = r88Var.x;
                x88Var3.J3 = true;
                x88Var3.setActive(false);
                break;
            default:
                ((cfb) r88Var.x.G1).g(false);
                break;
        }
    }
}
