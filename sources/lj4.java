// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj4 b;

    public /* synthetic */ lj4(qj4 qj4Var, byte b) {
        this.a = b;
        this.b = qj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qj4 qj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = qj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = qj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
