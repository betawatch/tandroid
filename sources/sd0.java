// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class sd0 implements fa4 {
    public final /* synthetic */ byte a;
    public final d38 b;
    public final bsa c;

    public sd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new d38(4);
                this.c = new bsa(-1, -1, "image/webp");
                break;
            default:
                this.b = new d38(4);
                this.c = new bsa(-1, -1, "image/avif");
                break;
        }
    }

    @Override // fa4
    public final fa4 a() {
        byte b = this.a;
        return this;
    }

    @Override // fa4
    public final int b(ga4 ga4Var, t21 t21Var) {
        byte b = this.a;
        bsa bsaVar = this.c;
        switch (b) {
        }
        return bsaVar.b(ga4Var, t21Var);
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        byte b = this.a;
        d38 d38Var = this.b;
        switch (b) {
            case 0:
                bd3 bd3Var = (bd3) ga4Var;
                bd3Var.a(4, false);
                d38Var.K(4);
                bd3Var.d(d38Var.a, 0, 4, false);
                if (d38Var.C() == 1718909296) {
                    d38Var.K(4);
                    bd3Var.d(d38Var.a, 0, 4, false);
                    if (d38Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                d38Var.K(4);
                bd3 bd3Var2 = (bd3) ga4Var;
                bd3Var2.d(d38Var.a, 0, 4, false);
                if (d38Var.C() == 1380533830) {
                    bd3Var2.a(4, false);
                    d38Var.K(4);
                    bd3Var2.d(d38Var.a, 0, 4, false);
                    if (d38Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        byte b = this.a;
        bsa bsaVar = this.c;
        switch (b) {
            case 0:
                bsaVar.d(j, j2);
                break;
            default:
                bsaVar.d(j, j2);
                break;
        }
    }

    @Override // fa4
    public final List e() {
        byte b = this.a;
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        bsa bsaVar = this.c;
        switch (b) {
            case 0:
                bsaVar.f(ha4Var);
                break;
            default:
                bsaVar.f(ha4Var);
                break;
        }
    }

    @Override // fa4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
