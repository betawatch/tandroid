// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class h49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n49 b;

    public /* synthetic */ h49(n49 n49Var, byte b) {
        this.a = b;
        this.b = n49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n49 n49Var = this.b;
        switch (b) {
            case 0:
                n49Var.e0 = true;
                break;
            case 1:
                n49Var.v();
                break;
            default:
                if (!n49Var.k0) {
                    pz6 pz6Var = n49Var.J;
                    pz6Var.getClass();
                    pz6Var.o(n49Var);
                    break;
                }
                break;
        }
    }
}
