// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class l28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g38 b;
    public final /* synthetic */ wt9 c;

    public /* synthetic */ l28(g38 g38Var, wt9 wt9Var, byte b) {
        this.a = b;
        this.b = g38Var;
        this.c = wt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt9 wt9Var = this.c;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.x0(wt9Var, true);
                break;
            default:
                g38Var.v0(wt9Var);
                break;
        }
    }
}
