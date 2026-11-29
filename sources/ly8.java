// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ly8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry8 b;

    public /* synthetic */ ly8(ry8 ry8Var, byte b) {
        this.a = b;
        this.b = ry8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ry8 ry8Var = this.b;
        switch (b) {
            case 0:
                ry8Var.e0 = true;
                break;
            case 1:
                ry8Var.r();
                break;
            default:
                if (!ry8Var.k0) {
                    uv6 uv6Var = ry8Var.J;
                    uv6Var.getClass();
                    uv6Var.r(ry8Var);
                    break;
                }
                break;
        }
    }
}
