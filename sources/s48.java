// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s48 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u58 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s48(u58 u58Var, boolean z, byte b) {
        this.a = b;
        this.b = u58Var;
        this.c = z;
    }

    @Override // qv3
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                e58 e58Var = u58Var.X0;
                if (pzaVar == u58Var.d1) {
                    u58Var.d1 = null;
                    if (!z2) {
                        e58Var.setVisibility(8);
                        tf8.e(u58Var.g1).g();
                        e58Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                o48 o48Var = u58Var.N0;
                if (pzaVar == u58Var.W0) {
                    u58Var.W0 = null;
                    if (!z2) {
                        o48Var.setVisibility(8);
                    }
                    o48Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
