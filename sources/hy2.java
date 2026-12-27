// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty2 b;

    public /* synthetic */ hy2(ty2 ty2Var, byte b) {
        this.a = b;
        this.b = ty2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty2 ty2Var = this.b;
        switch (b) {
            case 0:
                ty2Var.m0();
                break;
            case 1:
                if (ty2Var.N) {
                    ty2Var.d.d.requestFocus();
                    an.J3(ty2Var.d.d);
                    break;
                }
                break;
            default:
                ty2Var.presentFragment(rx1.ra(ty2Var.L), true);
                break;
        }
    }
}
