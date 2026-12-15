// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l48 implements nv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ l48(o58 o58Var, boolean z, byte b) {
        this.a = b;
        this.b = o58Var;
        this.c = z;
    }

    @Override // nv3
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                y48 y48Var = o58Var.X0;
                if (jzaVar == o58Var.d1) {
                    o58Var.d1 = null;
                    if (!z2) {
                        y48Var.setVisibility(8);
                        nf8.e(o58Var.g1).g();
                        y48Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                h48 h48Var = o58Var.N0;
                if (jzaVar == o58Var.W0) {
                    o58Var.W0 = null;
                    if (!z2) {
                        h48Var.setVisibility(8);
                    }
                    h48Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
