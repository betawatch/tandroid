// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fd0 implements l94 {
    public final /* synthetic */ byte a;
    public final m28 b;
    public final kra c;

    public fd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new m28(4);
                this.c = new kra(-1, -1, "image/webp");
                break;
            default:
                this.b = new m28(4);
                this.c = new kra(-1, -1, "image/avif");
                break;
        }
    }

    @Override // l94
    public final l94 a() {
        byte b = this.a;
        return this;
    }

    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.a;
        kra kraVar = this.c;
        switch (b) {
        }
        return kraVar.b(m94Var, h21Var);
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = (ic3) m94Var;
                ic3Var.a(4, false);
                m28Var.K(4);
                ic3Var.d(m28Var.a, 0, 4, false);
                if (m28Var.C() == 1718909296) {
                    m28Var.K(4);
                    ic3Var.d(m28Var.a, 0, 4, false);
                    if (m28Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                m28Var.K(4);
                ic3 ic3Var2 = (ic3) m94Var;
                ic3Var2.d(m28Var.a, 0, 4, false);
                if (m28Var.C() == 1380533830) {
                    ic3Var2.a(4, false);
                    m28Var.K(4);
                    ic3Var2.d(m28Var.a, 0, 4, false);
                    if (m28Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // l94
    public final void d(long j, long j2) {
        byte b = this.a;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                kraVar.d(j, j2);
                break;
            default:
                kraVar.d(j, j2);
                break;
        }
    }

    @Override // l94
    public final List e() {
        byte b = this.a;
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        byte b = this.a;
        kra kraVar = this.c;
        switch (b) {
            case 0:
                kraVar.f(n94Var);
                break;
            default:
                kraVar.f(n94Var);
                break;
        }
    }

    @Override // l94
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
