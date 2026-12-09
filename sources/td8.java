// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class td8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de8 b;

    public /* synthetic */ td8(de8 de8Var, byte b) {
        this.a = b;
        this.b = de8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de8 de8Var = this.b;
        switch (b) {
            case 0:
                ie8 ie8Var = de8Var.x;
                ee8 ee8Var = ie8Var.q1;
                if (ee8Var != null) {
                    zkb zkbVar = ((qkb) ee8Var).d;
                    zkbVar.Z0 = false;
                    zkbVar.U();
                }
                ie8Var.W0(false);
                ie8Var.H2 = true;
                ie8Var.k0.E(true);
                break;
            case 1:
                ie8 ie8Var2 = de8Var.x;
                ie8Var2.t3 = true;
                ie8Var2.setActive(false);
                break;
            case 2:
                ie8 ie8Var3 = de8Var.x;
                ie8Var3.t3 = true;
                ie8Var3.setActive(false);
                break;
            default:
                ((qkb) de8Var.x.q1).g(false);
                break;
        }
    }
}
