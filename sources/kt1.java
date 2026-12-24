// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kt1 extends bo0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ yx1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kt1(yx1 yx1Var, h8c h8cVar, int i, byte b) {
        super(i, h8cVar);
        this.s = b;
        this.w = yx1Var;
    }

    @Override // bo0, ao0
    public final int B1() {
        switch (this.s) {
            case 2:
                return e().B1();
            default:
                return super.B1();
        }
    }

    @Override // bo0, ao0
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

    public final bo0 e() {
        wx1 wx1Var;
        boolean z = yxa.B0;
        yx1 yx1Var = this.w;
        return (z && (wx1Var = yx1Var.Ma) != null && wx1Var.a()) ? yx1Var.x : yx1Var.y;
    }

    @Override // bo0, ao0
    public final int i() {
        int i;
        int i2;
        byte b = this.s;
        yx1 yx1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) yx1Var).currentAccount;
                if (!fie.d(i, yx1Var.Ma)) {
                    return l8c.E(or2.p(yx1Var.getThemedColor(l8c.De), j38.d4), yx1Var.Ma);
                }
                wx1 wx1Var = yx1Var.Ma;
                if (wx1Var == null || wx1Var.a()) {
                    a();
                    return l8c.E(this.d, yx1Var.Ma);
                }
                a();
                return or2.p(this.d, j38.s3);
            case 1:
                return yx1Var.x.i();
            case 2:
                return e().i();
            default:
                i2 = ((e) yx1Var).currentAccount;
                if (!fie.d(i2, yx1Var.Ma)) {
                    return or2.p(yx1Var.getThemedColor(l8c.X5), j38.d4);
                }
                wx1 wx1Var2 = yx1Var.Ma;
                if (wx1Var2 == null || wx1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return or2.p(this.d, j38.s3);
        }
    }

    @Override // bo0, ao0
    public final int k0() {
        wx1 wx1Var;
        switch (this.s) {
            case 0:
                int k0 = super.k0();
                if (k0 == 0 || (wx1Var = this.w.Ma) == null || !wx1Var.a()) {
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

    @Override // bo0, ao0
    public final int m1() {
        switch (this.s) {
            case 2:
                return e().m1();
            default:
                return super.m1();
        }
    }

    @Override // bo0, ao0
    public final int y0() {
        switch (this.s) {
            case 2:
                return e().y0();
            default:
                return super.y0();
        }
    }
}
