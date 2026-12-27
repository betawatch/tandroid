// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e10 b;

    public /* synthetic */ ir1(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                an.J3(e10Var);
                break;
            default:
                tw8 tw8Var = (tw8) e10Var.j2;
                vf2 vf2Var = tw8Var.n;
                if (vf2Var != null && vf2Var.getDelegate() != null) {
                    tw8Var.n.getDelegate().k1(tw8Var.n, false);
                    break;
                }
                break;
        }
    }
}
