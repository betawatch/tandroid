// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m55 b;

    public /* synthetic */ d55(m55 m55Var, byte b) {
        this.a = b;
        this.b = m55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m55 m55Var = this.b;
        switch (b) {
            case 0:
                m55Var.n.setVisibility(8);
                break;
            case 1:
                if (!m55Var.B) {
                    m55Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                m55Var.b.presentFragment(new fhb());
                break;
            case 3:
                m55Var.b.presentFragment(new c0c());
                break;
            case 4:
                if (!m55Var.A) {
                    m55Var.i.setVisibility(8);
                }
                m55Var.f.a.J0();
                break;
            default:
                m55Var.f();
                break;
        }
    }
}
