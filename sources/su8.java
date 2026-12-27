// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu8 b;

    public /* synthetic */ su8(uu8 uu8Var, byte b) {
        this.a = b;
        this.b = uu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uu8 uu8Var = this.b;
        switch (b) {
            case 0:
                uu8Var.d.a(false);
                break;
            default:
                Runnable runnable = uu8Var.L;
                uu8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = uu8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
