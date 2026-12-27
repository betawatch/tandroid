// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni7 b;

    public /* synthetic */ mi7(ni7 ni7Var, byte b) {
        this.a = b;
        this.b = ni7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni7 ni7Var = this.b;
        switch (b) {
            case 0:
                if (ni7Var.W != -1) {
                    e38.f(ni7Var.Y.g0.x).j(ni7Var.W);
                    ni7Var.W = -1;
                    break;
                }
                break;
            case 1:
                ni7Var.Y.i();
                break;
            default:
                if (ni7Var.W != -1) {
                    e38.f(ni7Var.Y.g0.x).j(ni7Var.W);
                    ni7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
