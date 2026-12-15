// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q92 b;

    public /* synthetic */ g92(q92 q92Var, byte b) {
        this.a = b;
        this.b = q92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q92 q92Var = this.b;
        switch (b) {
            case 0:
                q92 q92Var2 = this.b;
                q92Var2.X(true, 2147483646, 0, 0L, false);
                bd7 bd7Var = q92Var2.l0;
                if (bd7Var != null) {
                    bd7Var.f(false);
                    q92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                q92 q92Var3 = this.b;
                q92Var3.X(false, 0, 0, 0L, false);
                bd7 bd7Var2 = q92Var3.l0;
                if (bd7Var2 != null) {
                    bd7Var2.f(true);
                    q92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!dlc.h(q92Var.J).p()) {
                    new rt8(q92Var.d.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (q92Var.a0 && q92Var.c0 == null && q92Var.d0 == 0) {
                    q92Var.q0();
                    break;
                }
                break;
            case 4:
                or9 or9Var = q92Var.L;
                if (or9Var != null) {
                    or9Var.setSendEnabled(q92Var.K.P3());
                    break;
                }
                break;
            default:
                q92Var.y0();
                break;
        }
    }
}
