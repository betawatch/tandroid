// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dt1 extends xn0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ qx1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dt1(qx1 qx1Var, bqd bqdVar, int i, byte b) {
        super(i, bqdVar);
        this.s = b;
        this.w = qx1Var;
    }

    @Override // xn0, wn0
    public final int D1() {
        switch (this.s) {
            case 2:
                return e().D1();
            default:
                return super.D1();
        }
    }

    @Override // xn0, wn0
    public final int F0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().F0();
            default:
                return super.F0();
        }
    }

    public final xn0 e() {
        ox1 ox1Var;
        boolean z = pwa.B0;
        qx1 qx1Var = this.w;
        return (z && (ox1Var = qx1Var.Na) != null && ox1Var.a()) ? qx1Var.x : qx1Var.y;
    }

    @Override // xn0, wn0
    public final int l() {
        int i;
        int i2;
        byte b = this.s;
        qx1 qx1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) qx1Var).currentAccount;
                if (!d0g.d(i, qx1Var.Na)) {
                    return fqd.E(fr2.p(qx1Var.getThemedColor(fqd.De), q28.d4), qx1Var.Na);
                }
                ox1 ox1Var = qx1Var.Na;
                if (ox1Var == null || ox1Var.a()) {
                    a();
                    return fqd.E(this.d, qx1Var.Na);
                }
                a();
                return fr2.p(this.d, q28.s3);
            case 1:
                return qx1Var.x.l();
            case 2:
                return e().l();
            default:
                i2 = ((e) qx1Var).currentAccount;
                if (!d0g.d(i2, qx1Var.Na)) {
                    return fr2.p(qx1Var.getThemedColor(fqd.X5), q28.d4);
                }
                ox1 ox1Var2 = qx1Var.Na;
                if (ox1Var2 == null || ox1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return fr2.p(this.d, q28.s3);
        }
    }

    @Override // xn0, wn0
    public final int l0() {
        ox1 ox1Var;
        switch (this.s) {
            case 0:
                int l0 = super.l0();
                if (l0 == 0 || (ox1Var = this.w.Na) == null || !ox1Var.a()) {
                    return l0;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().l0();
            default:
                return super.l0();
        }
    }

    @Override // xn0, wn0
    public final int o1() {
        switch (this.s) {
            case 2:
                return e().o1();
            default:
                return super.o1();
        }
    }

    @Override // xn0, wn0
    public final int y0() {
        switch (this.s) {
            case 2:
                return e().y0();
            default:
                return super.y0();
        }
    }
}
