// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i78 b;

    public /* synthetic */ e78(i78 i78Var, byte b) {
        this.a = b;
        this.b = i78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i78 i78Var = this.b;
        switch (b) {
            case 0:
                if (i78Var.j2) {
                    i78Var.j2 = false;
                    i78Var.b2.setLoading(false);
                    i78Var.V0();
                    break;
                }
                break;
            case 1:
                if (!i78Var.h2) {
                    i78Var.h2 = true;
                    i78Var.g2 = false;
                    i78Var.f2 = false;
                    i78Var.dismiss();
                    Runnable runnable = i78Var.p2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!i78Var.i2) {
                    i78Var.i2 = true;
                    rh5 rh5Var = i78Var.r2;
                    if (rh5Var != null) {
                        rh5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                i78Var.U0();
                break;
            default:
                i78Var.dismiss();
                break;
        }
    }
}
