// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
