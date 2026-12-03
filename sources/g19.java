// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class g19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m19 b;

    public /* synthetic */ g19(m19 m19Var, byte b) {
        this.a = b;
        this.b = m19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m19 m19Var = this.b;
        switch (b) {
            case 0:
                m19Var.e0 = true;
                break;
            case 1:
                m19Var.t();
                break;
            default:
                if (!m19Var.k0) {
                    ux6 ux6Var = m19Var.J;
                    ux6Var.getClass();
                    ux6Var.t(m19Var);
                    break;
                }
                break;
        }
    }
}
