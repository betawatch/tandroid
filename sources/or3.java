// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr3 b;

    public /* synthetic */ or3(yr3 yr3Var, byte b) {
        this.a = b;
        this.b = yr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yr3 yr3Var = this.b;
        switch (b) {
            case 0:
                ep4 ep4Var = yr3Var.E0;
                if (ep4Var != null) {
                    ((fn3) ep4Var).i(false, null, yr3Var.C0, yr3Var.D0);
                    break;
                }
                break;
            default:
                yr3Var.c = vr3.d;
                yr3Var.M.clear();
                int i = yr3Var.J0;
                if (i >= 0 && i < yr3Var.b()) {
                    yr3Var.g(yr3Var.J0);
                }
                yr3Var.P();
                break;
        }
    }
}
