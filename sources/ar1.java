// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ar1 extends vm0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ wu1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar1(wu1 wu1Var, wue wueVar, int i, byte b) {
        super(i, wueVar);
        this.s = b;
        this.w = wu1Var;
    }

    @Override // vm0, um0
    public final int C0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().C0();
            default:
                return super.C0();
        }
    }

    @Override // vm0, um0
    public final int a0() {
        uu1 uu1Var;
        switch (this.s) {
            case 0:
                int a0 = super.a0();
                if (a0 == 0 || (uu1Var = this.w.Na) == null || !uu1Var.a()) {
                    return a0;
                }
                return 385875967;
            case 1:
                return 0;
            case 2:
                return e().a0();
            default:
                return super.a0();
        }
    }

    public final vm0 e() {
        uu1 uu1Var;
        boolean z = oia.B0;
        wu1 wu1Var = this.w;
        return (z && (uu1Var = wu1Var.Na) != null && uu1Var.a()) ? wu1Var.x : wu1Var.y;
    }

    @Override // vm0, um0
    public final int f1() {
        switch (this.s) {
            case 2:
                return e().f1();
            default:
                return super.f1();
        }
    }

    @Override // vm0, um0
    public final int j() {
        int i;
        int i2;
        byte b = this.s;
        wu1 wu1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) wu1Var).currentAccount;
                if (!u3h.d(i, wu1Var.Na)) {
                    return ave.E(en2.p(wu1Var.getThemedColor(ave.De), ws7.d4), wu1Var.Na);
                }
                uu1 uu1Var = wu1Var.Na;
                if (uu1Var == null || uu1Var.a()) {
                    a();
                    return ave.E(this.d, wu1Var.Na);
                }
                a();
                return en2.p(this.d, ws7.s3);
            case 1:
                return wu1Var.x.j();
            case 2:
                return e().j();
            default:
                i2 = ((e) wu1Var).currentAccount;
                if (!u3h.d(i2, wu1Var.Na)) {
                    return en2.p(wu1Var.getThemedColor(ave.X5), ws7.d4);
                }
                uu1 uu1Var2 = wu1Var.Na;
                if (uu1Var2 == null || uu1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return en2.p(this.d, ws7.s3);
        }
    }

    @Override // vm0, um0
    public final int o1() {
        switch (this.s) {
            case 2:
                return e().o1();
            default:
                return super.o1();
        }
    }

    @Override // vm0, um0
    public final int y0() {
        switch (this.s) {
            case 2:
                return e().y0();
            default:
                return super.y0();
        }
    }
}
