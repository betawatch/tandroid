// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m65 b;

    public /* synthetic */ d65(m65 m65Var, byte b) {
        this.a = b;
        this.b = m65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m65 m65Var = this.b;
        switch (b) {
            case 0:
                m65Var.n.setVisibility(8);
                break;
            case 1:
                if (!m65Var.B) {
                    m65Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                m65Var.b.presentFragment(new xhb());
                break;
            case 3:
                m65Var.b.presentFragment(new zjd());
                break;
            case 4:
                if (!m65Var.A) {
                    m65Var.i.setVisibility(8);
                }
                m65Var.f.a.F0();
                break;
            default:
                m65Var.f();
                break;
        }
    }
}
