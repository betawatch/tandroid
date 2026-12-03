// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k97 b;

    public /* synthetic */ j97(k97 k97Var, byte b) {
        this.a = b;
        this.b = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.b;
        switch (b) {
            case 0:
                if (k97Var.W != -1) {
                    ds7.f(k97Var.Y.d0.x).j(k97Var.W);
                    k97Var.W = -1;
                    break;
                }
                break;
            case 1:
                k97Var.Y.i();
                break;
            default:
                if (k97Var.W != -1) {
                    ds7.f(k97Var.Y.d0.x).j(k97Var.W);
                    k97Var.W = -1;
                    break;
                }
                break;
        }
    }
}
