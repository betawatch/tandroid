// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti4 b;

    public /* synthetic */ oi4(ti4 ti4Var, byte b) {
        this.a = b;
        this.b = ti4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti4 ti4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ti4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = ti4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
