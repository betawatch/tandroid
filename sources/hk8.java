// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk8 b;

    public /* synthetic */ hk8(rk8 rk8Var, byte b) {
        this.a = b;
        this.b = rk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rk8 rk8Var = this.b;
        switch (b) {
            case 0:
                if (rk8Var.K) {
                    rk8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                rk8Var.h();
                break;
            default:
                int i = rk8.u0;
                rk8Var.h();
                break;
        }
    }
}
