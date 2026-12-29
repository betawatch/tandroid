// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ur1 extends bn0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ yv1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur1(yv1 yv1Var, ule uleVar, int i, byte b) {
        super(i, uleVar);
        this.s = b;
        this.w = yv1Var;
    }

    @Override // bn0, an0
    public final int D0() {
        switch (this.s) {
            case 2:
                return e().D0();
            default:
                return super.D0();
        }
    }

    @Override // bn0, an0
    public final int N1() {
        switch (this.s) {
            case 2:
                return e().N1();
            default:
                return super.N1();
        }
    }

    @Override // bn0, an0
    public final int O0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().O0();
            default:
                return super.O0();
        }
    }

    public final bn0 e() {
        wv1 wv1Var;
        boolean z = apa.B0;
        yv1 yv1Var = this.w;
        return (z && (wv1Var = yv1Var.Na) != null && wv1Var.a()) ? yv1Var.x : yv1Var.y;
    }

    @Override // bn0, an0
    public final int k0() {
        wv1 wv1Var;
        switch (this.s) {
            case 0:
                int k0 = super.k0();
                if (k0 == 0 || (wv1Var = this.w.Na) == null || !wv1Var.a()) {
                    return k0;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().k0();
            default:
                return super.k0();
        }
    }

    @Override // bn0, an0
    public final int l() {
        int i;
        int i2;
        byte b = this.s;
        yv1 yv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) yv1Var).currentAccount;
                if (!awg.d(i, yv1Var.Na)) {
                    return yle.E(so2.p(yv1Var.getThemedColor(yle.De), ex7.d4), yv1Var.Na);
                }
                wv1 wv1Var = yv1Var.Na;
                if (wv1Var == null || wv1Var.a()) {
                    a();
                    return yle.E(this.d, yv1Var.Na);
                }
                a();
                return so2.p(this.d, ex7.s3);
            case 1:
                return yv1Var.x.l();
            case 2:
                return e().l();
            default:
                i2 = ((e) yv1Var).currentAccount;
                if (!awg.d(i2, yv1Var.Na)) {
                    return so2.p(yv1Var.getThemedColor(yle.X5), ex7.d4);
                }
                wv1 wv1Var2 = yv1Var.Na;
                if (wv1Var2 == null || wv1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return so2.p(this.d, ex7.s3);
        }
    }

    @Override // bn0, an0
    public final int v1() {
        switch (this.s) {
            case 2:
                return e().v1();
            default:
                return super.v1();
        }
    }
}
