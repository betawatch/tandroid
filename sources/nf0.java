// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nf0 implements mf4 {
    public final /* synthetic */ byte a;
    public final te8 b;
    public final q5b c;

    public nf0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new te8(4);
                this.c = new q5b(-1, -1, "image/webp");
                break;
            default:
                this.b = new te8(4);
                this.c = new q5b(-1, -1, "image/avif");
                break;
        }
    }

    @Override // mf4
    public final mf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // mf4
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b = this.a;
        q5b q5bVar = this.c;
        switch (b) {
        }
        return q5bVar.b(nf4Var, q41Var);
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        byte b = this.a;
        te8 te8Var = this.b;
        switch (b) {
            case 0:
                pg3 pg3Var = (pg3) nf4Var;
                pg3Var.a(4, false);
                te8Var.K(4);
                pg3Var.e(te8Var.a, 0, 4, false);
                if (te8Var.C() == 1718909296) {
                    te8Var.K(4);
                    pg3Var.e(te8Var.a, 0, 4, false);
                    if (te8Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                te8Var.K(4);
                pg3 pg3Var2 = (pg3) nf4Var;
                pg3Var2.e(te8Var.a, 0, 4, false);
                if (te8Var.C() == 1380533830) {
                    pg3Var2.a(4, false);
                    te8Var.K(4);
                    pg3Var2.e(te8Var.a, 0, 4, false);
                    if (te8Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        byte b = this.a;
        q5b q5bVar = this.c;
        switch (b) {
            case 0:
                q5bVar.d(j, j2);
                break;
            default:
                q5bVar.d(j, j2);
                break;
        }
    }

    @Override // mf4
    public final List e() {
        byte b = this.a;
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        byte b = this.a;
        q5b q5bVar = this.c;
        switch (b) {
            case 0:
                q5bVar.f(of4Var);
                break;
            default:
                q5bVar.f(of4Var);
                break;
        }
    }

    @Override // mf4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
