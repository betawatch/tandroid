// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class it1 extends ao0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ wx1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ it1(wx1 wx1Var, z6c z6cVar, int i, byte b) {
        super(i, z6cVar);
        this.s = b;
        this.w = wx1Var;
    }

    @Override // ao0, zn0
    public final int A1() {
        switch (this.s) {
            case 2:
                return e().A1();
            default:
                return super.A1();
        }
    }

    @Override // ao0, zn0
    public final int E0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().E0();
            default:
                return super.E0();
        }
    }

    public final ao0 e() {
        ux1 ux1Var;
        boolean z = xwa.B0;
        wx1 wx1Var = this.w;
        return (z && (ux1Var = wx1Var.Ma) != null && ux1Var.a()) ? wx1Var.x : wx1Var.y;
    }

    @Override // ao0, zn0
    public final int i() {
        int i;
        int i2;
        byte b = this.s;
        wx1 wx1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) wx1Var).currentAccount;
                if (!che.d(i, wx1Var.Ma)) {
                    return d7c.E(mr2.p(wx1Var.getThemedColor(d7c.De), v28.d4), wx1Var.Ma);
                }
                ux1 ux1Var = wx1Var.Ma;
                if (ux1Var == null || ux1Var.a()) {
                    a();
                    return d7c.E(this.d, wx1Var.Ma);
                }
                a();
                return mr2.p(this.d, v28.s3);
            case 1:
                return wx1Var.x.i();
            case 2:
                return e().i();
            default:
                i2 = ((e) wx1Var).currentAccount;
                if (!che.d(i2, wx1Var.Ma)) {
                    return mr2.p(wx1Var.getThemedColor(d7c.X5), v28.d4);
                }
                ux1 ux1Var2 = wx1Var.Ma;
                if (ux1Var2 == null || ux1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return mr2.p(this.d, v28.s3);
        }
    }

    @Override // ao0, zn0
    public final int j0() {
        ux1 ux1Var;
        switch (this.s) {
            case 0:
                int j0 = super.j0();
                if (j0 == 0 || (ux1Var = this.w.Ma) == null || !ux1Var.a()) {
                    return j0;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().j0();
            default:
                return super.j0();
        }
    }

    @Override // ao0, zn0
    public final int l1() {
        switch (this.s) {
            case 2:
                return e().l1();
            default:
                return super.l1();
        }
    }

    @Override // ao0, zn0
    public final int x0() {
        switch (this.s) {
            case 2:
                return e().x0();
            default:
                return super.x0();
        }
    }
}
