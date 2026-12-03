// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lr1 extends zl0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ bw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lr1(bw1 bw1Var, stb stbVar, int i, byte b) {
        super(i, stbVar);
        this.s = b;
        this.w = bw1Var;
    }

    @Override // zl0, yl0
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        bw1 bw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) bw1Var).currentAccount;
                if (!i0e.d(i, bw1Var.Da)) {
                    return lo2.o(bw1Var.getThemedColor(xtb.Je), es7.d4);
                }
                zv1 zv1Var = bw1Var.Da;
                if (zv1Var == null || zv1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return lo2.o(this.d, es7.s3);
            case 1:
                return bw1Var.x.Q1();
            default:
                i2 = ((e) bw1Var).currentAccount;
                if (!i0e.d(i2, bw1Var.Da)) {
                    return lo2.o(bw1Var.getThemedColor(xtb.d6), es7.d4);
                }
                zv1 zv1Var2 = bw1Var.Da;
                if (zv1Var2 == null || zv1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return lo2.o(this.d, es7.s3);
        }
    }

    @Override // zl0, yl0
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

    @Override // zl0, yl0
    public final int v0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.v0();
        }
    }
}
