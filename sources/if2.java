// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class if2 implements hl6, ila {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf2 b;

    public /* synthetic */ if2(jf2 jf2Var, byte b) {
        this.a = b;
        this.b = jf2Var;
    }

    @Override // hl6
    public final boolean b(il6 il6Var, boolean z) {
        nf2 nf2Var = this.b.d;
        return nf2Var.p0(nf2Var.a.E(((Integer) il6Var.getTag()).intValue()), !z, il6Var);
    }

    @Override // ila
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        jf2 jf2Var = this.b;
        switch (b) {
            case 1:
                nf2 nf2Var = jf2Var.d;
                if (nf2Var.r != null) {
                    int i2 = nf2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    nf2Var.s1 = i;
                    if (z) {
                        hf2 I0 = nf2Var.I0();
                        nf2Var.N0();
                        nf2Var.L0(I0);
                    }
                    nf2Var.a.g(nf2Var.S0);
                    break;
                }
                break;
            default:
                jf2Var.d.v1 = i + 1;
                break;
        }
    }

    @Override // ila
    public final void u() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }
}
