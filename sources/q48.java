// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q48 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ q48(s58 s58Var, boolean z, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = z;
    }

    @Override // qv3
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                c58 c58Var = s58Var.X0;
                if (nzaVar == s58Var.d1) {
                    s58Var.d1 = null;
                    if (!z2) {
                        c58Var.setVisibility(8);
                        rf8.e(s58Var.g1).g();
                        c58Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                m48 m48Var = s58Var.N0;
                if (nzaVar == s58Var.W0) {
                    s58Var.W0 = null;
                    if (!z2) {
                        m48Var.setVisibility(8);
                    }
                    m48Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
