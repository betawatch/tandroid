// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class o09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u09 b;

    public /* synthetic */ o09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                u09Var.e0 = true;
                break;
            case 1:
                u09Var.u();
                break;
            default:
                if (!u09Var.k0) {
                    bx6 bx6Var = u09Var.J;
                    bx6Var.getClass();
                    bx6Var.z(u09Var);
                    break;
                }
                break;
        }
    }
}
