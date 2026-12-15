// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb7 b;

    public /* synthetic */ ub7(vb7 vb7Var, byte b) {
        this.a = b;
        this.b = vb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vb7 vb7Var = this.b;
        switch (b) {
            case 0:
                if (vb7Var.W != -1) {
                    uv7.f(vb7Var.Y.d0.x).j(vb7Var.W);
                    vb7Var.W = -1;
                    break;
                }
                break;
            case 1:
                vb7Var.Y.i();
                break;
            default:
                if (vb7Var.W != -1) {
                    uv7.f(vb7Var.Y.d0.x).j(vb7Var.W);
                    vb7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
