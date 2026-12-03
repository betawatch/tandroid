// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mr1 extends am0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ cw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mr1(cw1 cw1Var, stb stbVar, int i, byte b) {
        super(i, stbVar);
        this.s = b;
        this.w = cw1Var;
    }

    @Override // am0, zl0
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        cw1 cw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) cw1Var).currentAccount;
                if (!h0e.d(i, cw1Var.Da)) {
                    return mo2.o(cw1Var.getThemedColor(wtb.Je), es7.d4);
                }
                aw1 aw1Var = cw1Var.Da;
                if (aw1Var == null || aw1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return mo2.o(this.d, es7.s3);
            case 1:
                return cw1Var.x.Q1();
            default:
                i2 = ((e) cw1Var).currentAccount;
                if (!h0e.d(i2, cw1Var.Da)) {
                    return mo2.o(cw1Var.getThemedColor(wtb.d6), es7.d4);
                }
                aw1 aw1Var2 = cw1Var.Da;
                if (aw1Var2 == null || aw1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return mo2.o(this.d, es7.s3);
        }
    }

    @Override // am0, zl0
    public final int V() {
        aw1 aw1Var;
        switch (this.s) {
            case 0:
                int V = super.V();
                if (V == 0 || (aw1Var = this.w.Da) == null || !aw1Var.b()) {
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
    public final int v0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.v0();
        }
    }
}
