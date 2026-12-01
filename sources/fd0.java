// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fd0 implements k94 {
    public final /* synthetic */ byte a;
    public final n28 b;
    public final lra c;

    public fd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new n28(4);
                this.c = new lra(-1, -1, "image/webp");
                break;
            default:
                this.b = new n28(4);
                this.c = new lra(-1, -1, "image/avif");
                break;
        }
    }

    @Override // k94
    public final k94 a() {
        byte b = this.a;
        return this;
    }

    @Override // k94
    public final int b(l94 l94Var, h21 h21Var) {
        byte b = this.a;
        lra lraVar = this.c;
        switch (b) {
        }
        return lraVar.b(l94Var, h21Var);
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        byte b = this.a;
        n28 n28Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = (ic3) l94Var;
                ic3Var.a(4, false);
                n28Var.K(4);
                ic3Var.d(n28Var.a, 0, 4, false);
                if (n28Var.C() == 1718909296) {
                    n28Var.K(4);
                    ic3Var.d(n28Var.a, 0, 4, false);
                    if (n28Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                n28Var.K(4);
                ic3 ic3Var2 = (ic3) l94Var;
                ic3Var2.d(n28Var.a, 0, 4, false);
                if (n28Var.C() == 1380533830) {
                    ic3Var2.a(4, false);
                    n28Var.K(4);
                    ic3Var2.d(n28Var.a, 0, 4, false);
                    if (n28Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // k94
    public final void d(long j, long j2) {
        byte b = this.a;
        lra lraVar = this.c;
        switch (b) {
            case 0:
                lraVar.d(j, j2);
                break;
            default:
                lraVar.d(j, j2);
                break;
        }
    }

    @Override // k94
    public final List e() {
        byte b = this.a;
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        byte b = this.a;
        lra lraVar = this.c;
        switch (b) {
            case 0:
                lraVar.f(m94Var);
                break;
            default:
                lraVar.f(m94Var);
                break;
        }
    }

    @Override // k94
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
