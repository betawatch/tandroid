// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tq1 extends sm0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ ku1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tq1(ku1 ku1Var, ave aveVar, int i, byte b) {
        super(i, aveVar);
        this.s = b;
        this.w = ku1Var;
    }

    @Override // sm0, rm0
    public final int T() {
        iu1 iu1Var;
        switch (this.s) {
            case 0:
                int T = super.T();
                if (T == 0 || (iu1Var = this.w.Na) == null || !iu1Var.a()) {
                    return T;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().T();
            default:
                return super.T();
        }
    }

    @Override // sm0, rm0
    public final int a1() {
        switch (this.s) {
            case 2:
                return e().a1();
            default:
                return super.a1();
        }
    }

    public final sm0 e() {
        iu1 iu1Var;
        boolean z = yda.B0;
        ku1 ku1Var = this.w;
        return (z && (iu1Var = ku1Var.Na) != null && iu1Var.a()) ? ku1Var.x : ku1Var.y;
    }

    @Override // sm0, rm0
    public final int l0() {
        switch (this.s) {
            case 2:
                return e().l0();
            default:
                return super.l0();
        }
    }

    @Override // sm0, rm0
    public final int m() {
        int i;
        int i2;
        byte b = this.s;
        ku1 ku1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) ku1Var).currentAccount;
                if (!n3h.d(i, ku1Var.Na)) {
                    return eve.E(im2.p(ku1Var.getThemedColor(eve.De), jq7.d4), ku1Var.Na);
                }
                iu1 iu1Var = ku1Var.Na;
                if (iu1Var == null || iu1Var.a()) {
                    a();
                    return eve.E(this.d, ku1Var.Na);
                }
                a();
                return im2.p(this.d, jq7.s3);
            case 1:
                return ku1Var.x.m();
            case 2:
                return e().m();
            default:
                i2 = ((e) ku1Var).currentAccount;
                if (!n3h.d(i2, ku1Var.Na)) {
                    return im2.p(ku1Var.getThemedColor(eve.X5), jq7.d4);
                }
                iu1 iu1Var2 = ku1Var.Na;
                if (iu1Var2 == null || iu1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return im2.p(this.d, jq7.s3);
        }
    }

    @Override // sm0, rm0
    public final int r0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().r0();
            default:
                return super.r0();
        }
    }

    @Override // sm0, rm0
    public final int w1() {
        switch (this.s) {
            case 2:
                return e().w1();
            default:
                return super.w1();
        }
    }
}
