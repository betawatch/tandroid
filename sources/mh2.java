// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements jn6, qsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh2 b;

    public /* synthetic */ mh2(nh2 nh2Var, byte b) {
        this.a = b;
        this.b = nh2Var;
    }

    @Override // jn6
    public final boolean a(kn6 kn6Var, boolean z) {
        rh2 rh2Var = this.b.d;
        return rh2Var.i0(rh2Var.a.E(((Integer) kn6Var.getTag()).intValue()), !z, kn6Var);
    }

    @Override // qsa
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        nh2 nh2Var = this.b;
        switch (b) {
            case 1:
                rh2 rh2Var = nh2Var.d;
                if (rh2Var.r != null) {
                    int i2 = rh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    rh2Var.p1 = i;
                    if (z) {
                        lh2 A0 = rh2Var.A0();
                        rh2Var.F0();
                        rh2Var.D0(A0);
                    }
                    rh2Var.a.g(rh2Var.P0);
                    break;
                }
                break;
            default:
                nh2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // qsa
    public final void p() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
