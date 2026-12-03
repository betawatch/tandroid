// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    tx6 tx6Var = m19Var.J;
                    tx6Var.getClass();
                    tx6Var.t(m19Var);
                    break;
                }
                break;
        }
    }
}
