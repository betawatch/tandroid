// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw5 b;

    public /* synthetic */ ow5(rw5 rw5Var, byte b) {
        this.a = b;
        this.b = rw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rw5 rw5Var = this.b;
        switch (b) {
            case 0:
                n21 n21Var = rw5Var.A;
                if (n21Var != null) {
                    rw5Var.a.g(n21Var);
                    rw5Var.A = null;
                    break;
                }
                break;
            default:
                rw5Var.a(null, true, null);
                break;
        }
    }
}
