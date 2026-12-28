// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m25 b;

    public /* synthetic */ c25(m25 m25Var, byte b) {
        this.a = b;
        this.b = m25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m25 m25Var = this.b;
        switch (b) {
            case 0:
                m25Var.n.setVisibility(8);
                break;
            case 1:
                if (!m25Var.B) {
                    m25Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                m25Var.b.presentFragment(new s7b());
                break;
            case 3:
                m25Var.b.presentFragment(new ade());
                break;
            case 4:
                if (!m25Var.A) {
                    m25Var.i.setVisibility(8);
                }
                ((ol9) m25Var.f.b).F0();
                break;
            default:
                m25Var.f();
                break;
        }
    }
}
