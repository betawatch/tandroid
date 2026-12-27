// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck2 implements rw6, d6b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk2 b;

    public /* synthetic */ ck2(dk2 dk2Var, byte b) {
        this.a = b;
        this.b = dk2Var;
    }

    @Override // rw6
    public final boolean c(sw6 sw6Var, boolean z) {
        hk2 hk2Var = this.b.d;
        return hk2Var.q0(hk2Var.a.E(((Integer) sw6Var.getTag()).intValue()), !z, sw6Var);
    }

    @Override // d6b
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        dk2 dk2Var = this.b;
        switch (b) {
            case 1:
                hk2 hk2Var = dk2Var.d;
                if (hk2Var.r != null) {
                    int i2 = hk2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    hk2Var.s1 = i;
                    if (z) {
                        bk2 I0 = hk2Var.I0();
                        hk2Var.N0();
                        hk2Var.L0(I0);
                    }
                    hk2Var.a.g(hk2Var.S0);
                    break;
                }
                break;
            default:
                dk2Var.d.v1 = i + 1;
                break;
        }
    }

    @Override // d6b
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
