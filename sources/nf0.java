// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nf0 implements lf4 {
    public final /* synthetic */ byte a;
    public final td8 b;
    public final r4b c;

    public nf0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new td8(4);
                this.c = new r4b(-1, -1, "image/webp");
                break;
            default:
                this.b = new td8(4);
                this.c = new r4b(-1, -1, "image/avif");
                break;
        }
    }

    @Override // lf4
    public final lf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte b = this.a;
        r4b r4bVar = this.c;
        switch (b) {
        }
        return r4bVar.b(mf4Var, p41Var);
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        byte b = this.a;
        td8 td8Var = this.b;
        switch (b) {
            case 0:
                og3 og3Var = (og3) mf4Var;
                og3Var.a(4, false);
                td8Var.K(4);
                og3Var.e(td8Var.a, 0, 4, false);
                if (td8Var.C() == 1718909296) {
                    td8Var.K(4);
                    og3Var.e(td8Var.a, 0, 4, false);
                    if (td8Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                td8Var.K(4);
                og3 og3Var2 = (og3) mf4Var;
                og3Var2.e(td8Var.a, 0, 4, false);
                if (td8Var.C() == 1380533830) {
                    og3Var2.a(4, false);
                    td8Var.K(4);
                    og3Var2.e(td8Var.a, 0, 4, false);
                    if (td8Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        byte b = this.a;
        r4b r4bVar = this.c;
        switch (b) {
            case 0:
                r4bVar.d(j, j2);
                break;
            default:
                r4bVar.d(j, j2);
                break;
        }
    }

    @Override // lf4
    public final List e() {
        byte b = this.a;
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        byte b = this.a;
        r4b r4bVar = this.c;
        switch (b) {
            case 0:
                r4bVar.f(nf4Var);
                break;
            default:
                r4bVar.f(nf4Var);
                break;
        }
    }

    @Override // lf4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
