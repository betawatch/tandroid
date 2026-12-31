// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij8 b;

    public /* synthetic */ gj8(ij8 ij8Var, byte b) {
        this.a = b;
        this.b = ij8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij8 ij8Var = this.b;
        switch (b) {
            case 0:
                ij8Var.d.a(false);
                break;
            default:
                Runnable runnable = ij8Var.L;
                ij8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ij8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
