// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r87 b;

    public /* synthetic */ q87(r87 r87Var, byte b) {
        this.a = b;
        this.b = r87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                if (r87Var.W != -1) {
                    or7.f(r87Var.Y.d0.x).j(r87Var.W);
                    r87Var.W = -1;
                    break;
                }
                break;
            case 1:
                r87Var.Y.i();
                break;
            default:
                if (r87Var.W != -1) {
                    or7.f(r87Var.Y.d0.x).j(r87Var.W);
                    r87Var.W = -1;
                    break;
                }
                break;
        }
    }
}
