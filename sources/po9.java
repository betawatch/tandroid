// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class po9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo9 b;

    public /* synthetic */ po9(vo9 vo9Var, byte b) {
        this.a = b;
        this.b = vo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                ur9 ur9Var = vo9Var.M2;
                if (ur9Var != null && vo9Var.g2 != null) {
                    vo9Var.N2 = true;
                    ur9Var.b().a.n(false);
                    try {
                        vo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gq9) vo9Var.g2).a(vo9Var, vo9Var.M2, true);
                    break;
                }
                break;
            case 1:
                vo9Var.L();
                break;
            default:
                vo9Var.Q();
                break;
        }
    }
}
