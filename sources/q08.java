// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u08 b;

    public /* synthetic */ q08(u08 u08Var, byte b) {
        this.a = b;
        this.b = u08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u08 u08Var = this.b;
        switch (b) {
            case 0:
                if (u08Var.g2) {
                    u08Var.g2 = false;
                    u08Var.Y1.setLoading(false);
                    u08Var.V0();
                    break;
                }
                break;
            case 1:
                if (!u08Var.e2) {
                    u08Var.e2 = true;
                    u08Var.d2 = false;
                    u08Var.c2 = false;
                    u08Var.dismiss();
                    Runnable runnable = u08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!u08Var.f2) {
                    u08Var.f2 = true;
                    vc5 vc5Var = u08Var.o2;
                    if (vc5Var != null) {
                        vc5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                u08Var.U0();
                break;
            default:
                u08Var.dismiss();
                break;
        }
    }
}
