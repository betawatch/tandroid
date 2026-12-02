// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
