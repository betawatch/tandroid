// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul3 b;

    public /* synthetic */ nl3(ul3 ul3Var, byte b) {
        this.a = b;
        this.b = ul3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ul3 ul3Var = this.b;
        switch (b) {
            case 0:
                ul3Var.V.e5(false);
                break;
            default:
                ul3Var.K();
                break;
        }
    }
}
