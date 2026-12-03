// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt5 b;

    public /* synthetic */ tt5(wt5 wt5Var, byte b) {
        this.a = b;
        this.b = wt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt5 wt5Var = this.b;
        switch (b) {
            case 0:
                u11 u11Var = wt5Var.A;
                if (u11Var != null) {
                    wt5Var.a.g(u11Var);
                    wt5Var.A = null;
                    break;
                }
                break;
            default:
                wt5Var.a(null, true, null);
                break;
        }
    }
}
