// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph2 implements jq6, bva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh2 b;

    public /* synthetic */ ph2(qh2 qh2Var, byte b) {
        this.a = b;
        this.b = qh2Var;
    }

    @Override // jq6
    public final boolean b(kq6 kq6Var, boolean z) {
        uh2 uh2Var = this.b.d;
        return uh2Var.q0(uh2Var.a.E(((Integer) kq6Var.getTag()).intValue()), !z, kq6Var);
    }

    @Override // bva
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        qh2 qh2Var = this.b;
        switch (b) {
            case 1:
                uh2 uh2Var = qh2Var.d;
                if (uh2Var.r != null) {
                    int i2 = uh2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    uh2Var.s1 = i;
                    if (z) {
                        oh2 I0 = uh2Var.I0();
                        uh2Var.N0();
                        uh2Var.L0(I0);
                    }
                    uh2Var.a.g(uh2Var.S0);
                    break;
                }
                break;
            default:
                qh2Var.d.v1 = i + 1;
                break;
        }
    }

    @Override // bva
    public final void o() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }
}
