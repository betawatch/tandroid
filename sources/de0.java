// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class de0 implements ma4 {
    public final /* synthetic */ byte a;
    public final z58 b;
    public final xua c;

    public de0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new z58(4);
                this.c = new xua(-1, -1, "image/webp");
                break;
            default:
                this.b = new z58(4);
                this.c = new xua(-1, -1, "image/avif");
                break;
        }
    }

    @Override // ma4
    public final ma4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        byte b = this.a;
        xua xuaVar = this.c;
        switch (b) {
        }
        return xuaVar.b(na4Var, e31Var);
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        byte b = this.a;
        z58 z58Var = this.b;
        switch (b) {
            case 0:
                md3 md3Var = (md3) na4Var;
                md3Var.a(4, false);
                z58Var.K(4);
                md3Var.d(z58Var.a, 0, 4, false);
                if (z58Var.C() == 1718909296) {
                    z58Var.K(4);
                    md3Var.d(z58Var.a, 0, 4, false);
                    if (z58Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                z58Var.K(4);
                md3 md3Var2 = (md3) na4Var;
                md3Var2.d(z58Var.a, 0, 4, false);
                if (z58Var.C() == 1380533830) {
                    md3Var2.a(4, false);
                    z58Var.K(4);
                    md3Var2.d(z58Var.a, 0, 4, false);
                    if (z58Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        byte b = this.a;
        xua xuaVar = this.c;
        switch (b) {
            case 0:
                xuaVar.d(j, j2);
                break;
            default:
                xuaVar.d(j, j2);
                break;
        }
    }

    @Override // ma4
    public final List e() {
        byte b = this.a;
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        byte b = this.a;
        xua xuaVar = this.c;
        switch (b) {
            case 0:
                xuaVar.f(oa4Var);
                break;
            default:
                xuaVar.f(oa4Var);
                break;
        }
    }

    @Override // ma4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
