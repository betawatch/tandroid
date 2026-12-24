// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mr1 extends jm0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ zv1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mr1(zv1 zv1Var, k0c k0cVar, int i, byte b) {
        super(i, k0cVar);
        this.s = b;
        this.w = zv1Var;
    }

    @Override // jm0, im0
    public final int H0() {
        switch (this.s) {
            case 2:
                return e().H0();
            default:
                return super.H0();
        }
    }

    @Override // jm0, im0
    public final int P0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().P0();
            default:
                return super.P0();
        }
    }

    @Override // jm0, im0
    public final int P1() {
        switch (this.s) {
            case 2:
                return e().P1();
            default:
                return super.P1();
        }
    }

    public final jm0 e() {
        xv1 xv1Var;
        zv1 zv1Var = this.w;
        return (zv1Var.R7() && (xv1Var = zv1Var.Ia) != null && xv1Var.a()) ? zv1Var.x : zv1Var.y;
    }

    @Override // jm0, im0
    public final int j() {
        int i;
        int i2;
        byte b = this.s;
        zv1 zv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) zv1Var).currentAccount;
                if (!v7e.d(i, zv1Var.Ia)) {
                    return p0c.E(fp2.p(zv1Var.getThemedColor(p0c.De), xw7.d4), zv1Var.Ia);
                }
                xv1 xv1Var = zv1Var.Ia;
                if (xv1Var == null || xv1Var.a()) {
                    a();
                    return p0c.E(this.d, zv1Var.Ia);
                }
                a();
                return fp2.p(this.d, xw7.s3);
            case 1:
                return zv1Var.x.j();
            case 2:
                return e().j();
            default:
                i2 = ((e) zv1Var).currentAccount;
                if (!v7e.d(i2, zv1Var.Ia)) {
                    return fp2.p(zv1Var.getThemedColor(p0c.X5), xw7.d4);
                }
                xv1 xv1Var2 = zv1Var.Ia;
                if (xv1Var2 == null || xv1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return fp2.p(this.d, xw7.s3);
        }
    }

    @Override // jm0, im0
    public final int r0() {
        xv1 xv1Var;
        switch (this.s) {
            case 0:
                int r0 = super.r0();
                if (r0 == 0 || (xv1Var = this.w.Ia) == null || !xv1Var.a()) {
                    return r0;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().r0();
            default:
                return super.r0();
        }
    }

    @Override // jm0, im0
    public final int y1() {
        switch (this.s) {
            case 2:
                return e().y1();
            default:
                return super.y1();
        }
    }
}
