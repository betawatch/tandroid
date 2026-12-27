// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk2 implements pw6, e5b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck2 b;

    public /* synthetic */ bk2(ck2 ck2Var, byte b) {
        this.a = b;
        this.b = ck2Var;
    }

    @Override // pw6
    public final boolean c(qw6 qw6Var, boolean z) {
        gk2 gk2Var = this.b.d;
        return gk2Var.q0(gk2Var.a.E(((Integer) qw6Var.getTag()).intValue()), !z, qw6Var);
    }

    @Override // e5b
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        ck2 ck2Var = this.b;
        switch (b) {
            case 1:
                gk2 gk2Var = ck2Var.d;
                if (gk2Var.r != null) {
                    int i2 = gk2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    gk2Var.s1 = i;
                    if (z) {
                        ak2 I0 = gk2Var.I0();
                        gk2Var.N0();
                        gk2Var.L0(I0);
                    }
                    gk2Var.a.g(gk2Var.S0);
                    break;
                }
                break;
            default:
                ck2Var.d.v1 = i + 1;
                break;
        }
    }

    @Override // e5b
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
