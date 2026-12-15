// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj9 b;

    public /* synthetic */ ij9(oj9 oj9Var, byte b) {
        this.a = b;
        this.b = oj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oj9 oj9Var = this.b;
        switch (b) {
            case 0:
                nj9 nj9Var = oj9Var.a;
                if (nj9Var != null) {
                    nj9Var.u();
                    break;
                }
                break;
            case 1:
                oj9Var.c.a(oj9Var.r);
                mj9 mj9Var = oj9Var.d;
                mj9Var.getClass();
                mj9Var.postRunnable(new lj9(mj9Var, (byte) 1));
                oj9Var.d = null;
                break;
            default:
                oj9Var.c.q(oj9Var.y);
                break;
        }
    }
}
