// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd9 b;

    public /* synthetic */ kd9(qd9 qd9Var, byte b) {
        this.a = b;
        this.b = qd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd9 qd9Var = this.b;
        switch (b) {
            case 0:
                qd9Var.h0 = true;
                break;
            case 1:
                qd9Var.w();
                break;
            default:
                if (!qd9Var.n0) {
                    b77 b77Var = qd9Var.M;
                    b77Var.getClass();
                    b77Var.b0(qd9Var);
                    break;
                }
                break;
        }
    }
}
