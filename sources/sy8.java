// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz8 b;

    public /* synthetic */ sy8(cz8 cz8Var, byte b) {
        this.a = b;
        this.b = cz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz8 cz8Var = this.b;
        switch (b) {
            case 0:
                cz8Var.c();
                break;
            case 1:
                cz8Var.d();
                break;
            case 2:
                cz8Var.g(false);
                break;
            default:
                cz8Var.e();
                break;
        }
    }
}
