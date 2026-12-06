// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rr1 extends em0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ gw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rr1(gw1 gw1Var, nvb nvbVar, int i, byte b) {
        super(i, nvbVar);
        this.s = b;
        this.w = gw1Var;
    }

    @Override // em0, dm0
    public final int D0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.D0();
        }
    }

    @Override // em0, dm0
    public final int U() {
        ew1 ew1Var;
        switch (this.s) {
            case 0:
                int U = super.U();
                if (U == 0 || (ew1Var = this.w.Da) == null || !ew1Var.b()) {
                    return U;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.U();
        }
    }

    @Override // em0, dm0
    public final int a2() {
        int i;
        int i2;
        byte b = this.s;
        gw1 gw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) gw1Var).currentAccount;
                if (!c2e.d(i, gw1Var.Da)) {
                    return qo2.o(gw1Var.getThemedColor(svb.Je), yt7.d4);
                }
                ew1 ew1Var = gw1Var.Da;
                if (ew1Var == null || ew1Var.b()) {
                    a();
                    return this.d;
                }
                a();
                return qo2.o(this.d, yt7.s3);
            case 1:
                return gw1Var.x.a2();
            default:
                i2 = ((e) gw1Var).currentAccount;
                if (!c2e.d(i2, gw1Var.Da)) {
                    return qo2.o(gw1Var.getThemedColor(svb.d6), yt7.d4);
                }
                ew1 ew1Var2 = gw1Var.Da;
                if (ew1Var2 == null || ew1Var2.b()) {
                    a();
                    return this.d;
                }
                a();
                return qo2.o(this.d, yt7.s3);
        }
    }
}
