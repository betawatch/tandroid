// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt8 b;

    public /* synthetic */ kt8(mt8 mt8Var, byte b) {
        this.a = b;
        this.b = mt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                mt8Var.d.a(false);
                break;
            default:
                Runnable runnable = mt8Var.L;
                mt8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = mt8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
