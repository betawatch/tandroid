// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lr1 extends am0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ bw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lr1(bw1 bw1Var, hvb hvbVar, int i, byte b) {
        super(i, hvbVar);
        this.s = b;
        this.w = bw1Var;
    }

    @Override // am0, zl0
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        bw1 bw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) bw1Var).currentAccount;
                if (!x1e.d(i, bw1Var.Da)) {
                    return mo2.o(bw1Var.getThemedColor(lvb.Je), rt7.d4);
                }
                zv1 zv1Var = bw1Var.Da;
                if (zv1Var == null || zv1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return mo2.o(this.d, rt7.s3);
            case 1:
                return bw1Var.x.Q1();
            default:
                i2 = ((e) bw1Var).currentAccount;
                if (!x1e.d(i2, bw1Var.Da)) {
                    return mo2.o(bw1Var.getThemedColor(lvb.d6), rt7.d4);
                }
                zv1 zv1Var2 = bw1Var.Da;
                if (zv1Var2 == null || zv1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return mo2.o(this.d, rt7.s3);
        }
    }

    @Override // am0, zl0
    public final int V() {
        zv1 zv1Var;
        switch (this.s) {
            case 0:
                int V = super.V();
                if (V == 0 || (zv1Var = this.w.Da) == null || !zv1Var.b()) {
                    return V;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.V();
        }
    }

    @Override // am0, zl0
    public final int w0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.w0();
        }
    }
}
