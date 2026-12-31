// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class st6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ st6(cw6 cw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6Var.u0[z ? 1 : 0] = i;
                break;
            default:
                cw6Var.A0[z ? 1 : 0] = false;
                cw6Var.B0[z ? 1 : 0] = true;
                cw6Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
