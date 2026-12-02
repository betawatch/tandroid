// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class p09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v09 b;

    public /* synthetic */ p09(v09 v09Var, byte b) {
        this.a = b;
        this.b = v09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v09 v09Var = this.b;
        switch (b) {
            case 0:
                v09Var.e0 = true;
                break;
            case 1:
                v09Var.u();
                break;
            default:
                if (!v09Var.k0) {
                    ax6 ax6Var = v09Var.J;
                    ax6Var.getClass();
                    ax6Var.z(v09Var);
                    break;
                }
                break;
        }
    }
}
