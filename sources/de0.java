// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class de0 implements la4 {
    public final /* synthetic */ byte a;
    public final o58 b;
    public final rua c;

    public de0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new o58(4);
                this.c = new rua(-1, -1, "image/webp");
                break;
            default:
                this.b = new o58(4);
                this.c = new rua(-1, -1, "image/avif");
                break;
        }
    }

    @Override // la4
    public final la4 a() {
        byte b = this.a;
        return this;
    }

    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b = this.a;
        rua ruaVar = this.c;
        switch (b) {
        }
        return ruaVar.b(ma4Var, e31Var);
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                kd3 kd3Var = (kd3) ma4Var;
                kd3Var.a(4, false);
                o58Var.K(4);
                kd3Var.d(o58Var.a, 0, 4, false);
                if (o58Var.C() == 1718909296) {
                    o58Var.K(4);
                    kd3Var.d(o58Var.a, 0, 4, false);
                    if (o58Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                o58Var.K(4);
                kd3 kd3Var2 = (kd3) ma4Var;
                kd3Var2.d(o58Var.a, 0, 4, false);
                if (o58Var.C() == 1380533830) {
                    kd3Var2.a(4, false);
                    o58Var.K(4);
                    kd3Var2.d(o58Var.a, 0, 4, false);
                    if (o58Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        byte b = this.a;
        rua ruaVar = this.c;
        switch (b) {
            case 0:
                ruaVar.d(j, j2);
                break;
            default:
                ruaVar.d(j, j2);
                break;
        }
    }

    @Override // la4
    public final List e() {
        byte b = this.a;
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        byte b = this.a;
        rua ruaVar = this.c;
        switch (b) {
            case 0:
                ruaVar.f(na4Var);
                break;
            default:
                ruaVar.f(na4Var);
                break;
        }
    }

    @Override // la4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
