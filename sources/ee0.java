// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ee0 implements cb4 {
    public final /* synthetic */ byte a;
    public final t68 b;
    public final dwa c;

    public ee0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new t68(4);
                this.c = new dwa(-1, -1, "image/webp");
                break;
            default:
                this.b = new t68(4);
                this.c = new dwa(-1, -1, "image/avif");
                break;
        }
    }

    @Override // cb4
    public final cb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // cb4
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.a;
        dwa dwaVar = this.c;
        switch (b) {
        }
        return dwaVar.b(db4Var, e31Var);
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        t68 t68Var = this.b;
        switch (b) {
            case 0:
                yd3 yd3Var = (yd3) db4Var;
                yd3Var.a(4, false);
                t68Var.K(4);
                yd3Var.f(t68Var.a, 0, 4, false);
                if (t68Var.C() == 1718909296) {
                    t68Var.K(4);
                    yd3Var.f(t68Var.a, 0, 4, false);
                    if (t68Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                t68Var.K(4);
                yd3 yd3Var2 = (yd3) db4Var;
                yd3Var2.f(t68Var.a, 0, 4, false);
                if (t68Var.C() == 1380533830) {
                    yd3Var2.a(4, false);
                    t68Var.K(4);
                    yd3Var2.f(t68Var.a, 0, 4, false);
                    if (t68Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        byte b = this.a;
        dwa dwaVar = this.c;
        switch (b) {
            case 0:
                dwaVar.d(j, j2);
                break;
            default:
                dwaVar.d(j, j2);
                break;
        }
    }

    @Override // cb4
    public final List e() {
        byte b = this.a;
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        dwa dwaVar = this.c;
        switch (b) {
            case 0:
                dwaVar.f(eb4Var);
                break;
            default:
                dwaVar.f(eb4Var);
                break;
        }
    }

    @Override // cb4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
