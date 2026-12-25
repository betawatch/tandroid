// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ub8 implements jz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc8 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ub8(xc8 xc8Var, boolean z, byte b) {
        this.a = b;
        this.b = xc8Var;
        this.c = z;
    }

    @Override // jz3
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                ic8 ic8Var = xc8Var.c1;
                if (h8bVar == xc8Var.i1) {
                    xc8Var.i1 = null;
                    if (!z2) {
                        ic8Var.setVisibility(8);
                        vm8.e(xc8Var.l1).g();
                        ic8Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                qb8 qb8Var = xc8Var.Q0;
                if (h8bVar == xc8Var.b1) {
                    xc8Var.b1 = null;
                    if (!z2) {
                        qb8Var.setVisibility(8);
                    }
                    qb8Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
