// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg2 implements mn6, eqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;

    public /* synthetic */ dg2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override // mn6
    public final boolean b(nn6 nn6Var, boolean z) {
        ig2 ig2Var = this.b.d;
        return ig2Var.p0(ig2Var.a.E(((Integer) nn6Var.getTag()).intValue()), !z, nn6Var);
    }

    @Override // eqa
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        eg2 eg2Var = this.b;
        switch (b) {
            case 1:
                ig2 ig2Var = eg2Var.d;
                if (ig2Var.r != null) {
                    int i2 = ig2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    ig2Var.s1 = i;
                    if (z) {
                        cg2 I0 = ig2Var.I0();
                        ig2Var.N0();
                        ig2Var.L0(I0);
                    }
                    ig2Var.a.g(ig2Var.S0);
                    break;
                }
                break;
            default:
                eg2Var.d.v1 = i + 1;
                break;
        }
    }

    @Override // eqa
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }
}
