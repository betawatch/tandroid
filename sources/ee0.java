// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ee0 implements cb4 {
    public final /* synthetic */ byte a;
    public final v68 b;
    public final fwa c;

    public ee0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new v68(4);
                this.c = new fwa(-1, -1, "image/webp");
                break;
            default:
                this.b = new v68(4);
                this.c = new fwa(-1, -1, "image/avif");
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
        fwa fwaVar = this.c;
        switch (b) {
        }
        return fwaVar.b(db4Var, e31Var);
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        v68 v68Var = this.b;
        switch (b) {
            case 0:
                yd3 yd3Var = (yd3) db4Var;
                yd3Var.a(4, false);
                v68Var.K(4);
                yd3Var.f(v68Var.a, 0, 4, false);
                if (v68Var.C() == 1718909296) {
                    v68Var.K(4);
                    yd3Var.f(v68Var.a, 0, 4, false);
                    if (v68Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                v68Var.K(4);
                yd3 yd3Var2 = (yd3) db4Var;
                yd3Var2.f(v68Var.a, 0, 4, false);
                if (v68Var.C() == 1380533830) {
                    yd3Var2.a(4, false);
                    v68Var.K(4);
                    yd3Var2.f(v68Var.a, 0, 4, false);
                    if (v68Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        byte b = this.a;
        fwa fwaVar = this.c;
        switch (b) {
            case 0:
                fwaVar.d(j, j2);
                break;
            default:
                fwaVar.d(j, j2);
                break;
        }
    }

    @Override // cb4
    public final List e() {
        byte b = this.a;
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        fwa fwaVar = this.c;
        switch (b) {
            case 0:
                fwaVar.f(eb4Var);
                break;
            default:
                fwaVar.f(eb4Var);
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
