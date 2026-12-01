// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
