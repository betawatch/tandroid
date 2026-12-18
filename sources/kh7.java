// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh7 b;

    public /* synthetic */ kh7(lh7 lh7Var, byte b) {
        this.a = b;
        this.b = lh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lh7 lh7Var = this.b;
        switch (b) {
            case 0:
                if (lh7Var.W != -1) {
                    v18.f(lh7Var.Y.g0.x).j(lh7Var.W);
                    lh7Var.W = -1;
                    break;
                }
                break;
            case 1:
                lh7Var.Y.i();
                break;
            default:
                if (lh7Var.W != -1) {
                    v18.f(lh7Var.Y.g0.x).j(lh7Var.W);
                    lh7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
