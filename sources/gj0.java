// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij0 b;

    public /* synthetic */ gj0(ij0 ij0Var, byte b) {
        this.a = b;
        this.b = ij0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij0 ij0Var = this.b;
        switch (b) {
            case 0:
                ij0Var.a(null, false);
                break;
            default:
                ij0Var.b(true);
                break;
        }
    }
}
