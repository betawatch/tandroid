// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ee0 implements za4 {
    public final /* synthetic */ byte a;
    public final p68 b;
    public final zva c;

    public ee0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new p68(4);
                this.c = new zva(-1, -1, "image/webp");
                break;
            default:
                this.b = new p68(4);
                this.c = new zva(-1, -1, "image/avif");
                break;
        }
    }

    @Override // za4
    public final za4 a() {
        byte b = this.a;
        return this;
    }

    @Override // za4
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b = this.a;
        zva zvaVar = this.c;
        switch (b) {
        }
        return zvaVar.b(ab4Var, e31Var);
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        byte b = this.a;
        p68 p68Var = this.b;
        switch (b) {
            case 0:
                yd3 yd3Var = (yd3) ab4Var;
                yd3Var.a(4, false);
                p68Var.K(4);
                yd3Var.f(p68Var.a, 0, 4, false);
                if (p68Var.C() == 1718909296) {
                    p68Var.K(4);
                    yd3Var.f(p68Var.a, 0, 4, false);
                    if (p68Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                p68Var.K(4);
                yd3 yd3Var2 = (yd3) ab4Var;
                yd3Var2.f(p68Var.a, 0, 4, false);
                if (p68Var.C() == 1380533830) {
                    yd3Var2.a(4, false);
                    p68Var.K(4);
                    yd3Var2.f(p68Var.a, 0, 4, false);
                    if (p68Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        byte b = this.a;
        zva zvaVar = this.c;
        switch (b) {
            case 0:
                zvaVar.d(j, j2);
                break;
            default:
                zvaVar.d(j, j2);
                break;
        }
    }

    @Override // za4
    public final List e() {
        byte b = this.a;
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        byte b = this.a;
        zva zvaVar = this.c;
        switch (b) {
            case 0:
                zvaVar.f(bb4Var);
                break;
            default:
                zvaVar.f(bb4Var);
                break;
        }
    }

    @Override // za4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
