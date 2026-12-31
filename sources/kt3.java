// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt3 b;
    public final /* synthetic */ nt3 c;

    public /* synthetic */ kt3(mt3 mt3Var, nt3 nt3Var, byte b) {
        this.a = b;
        this.b = mt3Var;
        this.c = nt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt3 nt3Var = this.c;
        mt3 mt3Var = this.b;
        switch (b) {
            case 0:
                nt3Var.J(mt3Var.a, mt3Var.b);
                break;
            default:
                nt3Var.y(mt3Var.a, mt3Var.b);
                break;
        }
    }
}
