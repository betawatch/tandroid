// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ n38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.c = null;
                g88 g88Var = q38Var.a;
                if (g88Var != null) {
                    g88Var.x0();
                    break;
                }
                break;
            default:
                q38Var.b();
                break;
        }
    }
}
