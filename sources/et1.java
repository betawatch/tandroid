// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class et1 extends xn0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ rx1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ et1(rx1 rx1Var, krd krdVar, int i, byte b) {
        super(i, krdVar);
        this.s = b;
        this.w = rx1Var;
    }

    @Override // xn0, wn0
    public final int E1() {
        switch (this.s) {
            case 2:
                return e().E1();
            default:
                return super.E1();
        }
    }

    @Override // xn0, wn0
    public final int G0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().G0();
            default:
                return super.G0();
        }
    }

    public final xn0 e() {
        px1 px1Var;
        boolean z = pxa.B0;
        rx1 rx1Var = this.w;
        return (z && (px1Var = rx1Var.Na) != null && px1Var.a()) ? rx1Var.x : rx1Var.y;
    }

    @Override // xn0, wn0
    public final int l() {
        int i;
        int i2;
        byte b = this.s;
        rx1 rx1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) rx1Var).currentAccount;
                if (!r1g.d(i, rx1Var.Na)) {
                    return ord.E(gr2.p(rx1Var.getThemedColor(ord.De), e38.d4), rx1Var.Na);
                }
                px1 px1Var = rx1Var.Na;
                if (px1Var == null || px1Var.a()) {
                    a();
                    return ord.E(this.d, rx1Var.Na);
                }
                a();
                return gr2.p(this.d, e38.s3);
            case 1:
                return rx1Var.x.l();
            case 2:
                return e().l();
            default:
                i2 = ((e) rx1Var).currentAccount;
                if (!r1g.d(i2, rx1Var.Na)) {
                    return gr2.p(rx1Var.getThemedColor(ord.X5), e38.d4);
                }
                px1 px1Var2 = rx1Var.Na;
                if (px1Var2 == null || px1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return gr2.p(this.d, e38.s3);
        }
    }

    @Override // xn0, wn0
    public final int m0() {
        px1 px1Var;
        switch (this.s) {
            case 0:
                int m0 = super.m0();
                if (m0 == 0 || (px1Var = this.w.Na) == null || !px1Var.a()) {
                    return m0;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().m0();
            default:
                return super.m0();
        }
    }

    @Override // xn0, wn0
    public final int p1() {
        switch (this.s) {
            case 2:
                return e().p1();
            default:
                return super.p1();
        }
    }

    @Override // xn0, wn0
    public final int z0() {
        switch (this.s) {
            case 2:
                return e().z0();
            default:
                return super.z0();
        }
    }
}
