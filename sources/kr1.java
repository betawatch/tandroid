// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kr1 extends cm0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ zv1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr1(zv1 zv1Var, wqb wqbVar, int i, byte b) {
        super(i, wqbVar);
        this.s = b;
        this.w = zv1Var;
    }

    @Override // cm0, bm0
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        zv1 zv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) zv1Var).currentAccount;
                if (!swd.d(i, zv1Var.Ca)) {
                    return co2.p(zv1Var.getThemedColor(brb.Je), op7.d4);
                }
                xv1 xv1Var = zv1Var.Ca;
                if (xv1Var == null || xv1Var.a()) {
                    a();
                    return this.d;
                }
                a();
                return co2.p(this.d, op7.s3);
            case 1:
                return zv1Var.x.Q1();
            default:
                i2 = ((e) zv1Var).currentAccount;
                if (!swd.d(i2, zv1Var.Ca)) {
                    return co2.p(zv1Var.getThemedColor(brb.d6), op7.d4);
                }
                xv1 xv1Var2 = zv1Var.Ca;
                if (xv1Var2 == null || xv1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return co2.p(this.d, op7.s3);
        }
    }

    @Override // cm0, bm0
    public final int X() {
        xv1 xv1Var;
        switch (this.s) {
            case 0:
                int X = super.X();
                if (X == 0 || (xv1Var = this.w.Ca) == null || !xv1Var.a()) {
                    return X;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.X();
        }
    }

    @Override // cm0, bm0
    public final int x0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.x0();
        }
    }
}
