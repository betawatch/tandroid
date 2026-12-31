// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p87 b;

    public /* synthetic */ o87(p87 p87Var, byte b) {
        this.a = b;
        this.b = p87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p87 p87Var = this.b;
        switch (b) {
            case 0:
                if (p87Var.W != -1) {
                    ws7.f(p87Var.Y.g0.x).j(p87Var.W);
                    p87Var.W = -1;
                    break;
                }
                break;
            case 1:
                p87Var.Y.i();
                break;
            default:
                if (p87Var.W != -1) {
                    ws7.f(p87Var.Y.g0.x).j(p87Var.W);
                    p87Var.W = -1;
                    break;
                }
                break;
        }
    }
}
