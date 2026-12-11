// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ur1 extends km0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ hw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur1(hw1 hw1Var, ewb ewbVar, int i, byte b) {
        super(i, ewbVar);
        this.s = b;
        this.w = hw1Var;
    }

    @Override // km0, jm0
    public final int F0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.F0();
        }
    }

    @Override // km0, jm0
    public final int U() {
        fw1 fw1Var;
        switch (this.s) {
            case 0:
                int U = super.U();
                if (U == 0 || (fw1Var = this.w.Ha) == null || !fw1Var.b()) {
                    return U;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.U();
        }
    }

    @Override // km0, jm0
    public final int b2() {
        int i;
        int i2;
        byte b = this.s;
        hw1 hw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) hw1Var).currentAccount;
                if (!o2e.d(i, hw1Var.Ha)) {
                    return vo2.o(hw1Var.getThemedColor(jwb.Je), ru7.d4);
                }
                fw1 fw1Var = hw1Var.Ha;
                if (fw1Var == null || fw1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return vo2.o(this.d, ru7.s3);
            case 1:
                return hw1Var.x.b2();
            default:
                i2 = ((e) hw1Var).currentAccount;
                if (!o2e.d(i2, hw1Var.Ha)) {
                    return vo2.o(hw1Var.getThemedColor(jwb.d6), ru7.d4);
                }
                fw1 fw1Var2 = hw1Var.Ha;
                if (fw1Var2 == null || fw1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return vo2.o(this.d, ru7.s3);
        }
    }
}
