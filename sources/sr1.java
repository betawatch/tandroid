// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sr1 extends km0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ gw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr1(gw1 gw1Var, rxb rxbVar, int i, byte b) {
        super(i, rxbVar);
        this.s = b;
        this.w = gw1Var;
    }

    @Override // km0, jm0
    public final int A0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.A0();
        }
    }

    @Override // km0, jm0
    public final int K1() {
        int i;
        int i2;
        byte b = this.s;
        gw1 gw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) gw1Var).currentAccount;
                if (!g4e.d(i, gw1Var.Ga)) {
                    return hp2.o(gw1Var.getThemedColor(vxb.De), ov7.d4);
                }
                ew1 ew1Var = gw1Var.Ga;
                if (ew1Var == null || ew1Var.a()) {
                    a();
                    return this.d;
                }
                a();
                return hp2.o(this.d, ov7.s3);
            case 1:
                return gw1Var.x.K1();
            default:
                i2 = ((e) gw1Var).currentAccount;
                if (!g4e.d(i2, gw1Var.Ga)) {
                    return hp2.o(gw1Var.getThemedColor(vxb.X5), ov7.d4);
                }
                ew1 ew1Var2 = gw1Var.Ga;
                if (ew1Var2 == null || ew1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return hp2.o(this.d, ov7.s3);
        }
    }

    @Override // km0, jm0
    public final int M() {
        ew1 ew1Var;
        switch (this.s) {
            case 0:
                int M = super.M();
                if (M == 0 || (ew1Var = this.w.Ga) == null || !ew1Var.a()) {
                    return M;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.M();
        }
    }
}
