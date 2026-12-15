// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p48 implements pv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r58 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p48(r58 r58Var, boolean z, byte b) {
        this.a = b;
        this.b = r58Var;
        this.c = z;
    }

    @Override // pv3
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                b58 b58Var = r58Var.X0;
                if (mzaVar == r58Var.d1) {
                    r58Var.d1 = null;
                    if (!z2) {
                        b58Var.setVisibility(8);
                        qf8.e(r58Var.g1).g();
                        b58Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                l48 l48Var = r58Var.N0;
                if (mzaVar == r58Var.W0) {
                    r58Var.W0 = null;
                    if (!z2) {
                        l48Var.setVisibility(8);
                    }
                    l48Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
