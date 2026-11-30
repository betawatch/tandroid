// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg2 implements pk6, lpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg2 b;

    public /* synthetic */ fg2(gg2 gg2Var, byte b) {
        this.a = b;
        this.b = gg2Var;
    }

    @Override // pk6
    public final boolean a(qk6 qk6Var, boolean z) {
        kg2 kg2Var = this.b.d;
        return kg2Var.g0(kg2Var.a.E(((Integer) qk6Var.getTag()).intValue()), !z, qk6Var);
    }

    @Override // lpa
    public final void l(int i) {
        byte b = this.a;
        boolean z = true;
        gg2 gg2Var = this.b;
        switch (b) {
            case 1:
                kg2 kg2Var = gg2Var.d;
                if (kg2Var.r != null) {
                    int i2 = kg2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    kg2Var.p1 = i;
                    if (z) {
                        eg2 z0 = kg2Var.z0();
                        kg2Var.E0();
                        kg2Var.C0(z0);
                    }
                    kg2Var.a.g(kg2Var.P0);
                    break;
                }
                break;
            default:
                gg2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // lpa
    public final void n() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
