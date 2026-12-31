// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class du2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu2 b;

    public /* synthetic */ du2(nu2 nu2Var, byte b) {
        this.a = b;
        this.b = nu2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu2 nu2Var = this.b;
        switch (b) {
            case 0:
                if (nu2Var.N) {
                    nu2Var.d.d.requestFocus();
                    pm.J3(nu2Var.d.d);
                    break;
                }
                break;
            case 1:
                nu2Var.l0();
                break;
            default:
                nu2Var.presentFragment(wu1.ra(nu2Var.L), true);
                break;
        }
    }
}
