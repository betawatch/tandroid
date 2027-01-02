// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oe0 implements e84 {
    public final /* synthetic */ byte a;
    public final r18 b;
    public final vka c;

    public oe0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new r18(4);
                this.c = new vka(-1, -1, "image/webp");
                break;
            default:
                this.b = new r18(4);
                this.c = new vka(-1, -1, "image/avif");
                break;
        }
    }

    @Override // e84
    public final e84 a() {
        byte b = this.a;
        return this;
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        byte b = this.a;
        vka vkaVar = this.c;
        switch (b) {
        }
        return vkaVar.b(f84Var, y21Var);
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        byte b = this.a;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                ab3 ab3Var = (ab3) f84Var;
                ab3Var.a(4, false);
                r18Var.K(4);
                ab3Var.j(r18Var.a, 0, 4, false);
                if (r18Var.C() == 1718909296) {
                    r18Var.K(4);
                    ab3Var.j(r18Var.a, 0, 4, false);
                    if (r18Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                r18Var.K(4);
                ab3 ab3Var2 = (ab3) f84Var;
                ab3Var2.j(r18Var.a, 0, 4, false);
                if (r18Var.C() == 1380533830) {
                    ab3Var2.a(4, false);
                    r18Var.K(4);
                    ab3Var2.j(r18Var.a, 0, 4, false);
                    if (r18Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        byte b = this.a;
        vka vkaVar = this.c;
        switch (b) {
            case 0:
                vkaVar.d(j, j2);
                break;
            default:
                vkaVar.d(j, j2);
                break;
        }
    }

    @Override // e84
    public final List e() {
        byte b = this.a;
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        byte b = this.a;
        vka vkaVar = this.c;
        switch (b) {
            case 0:
                vkaVar.f(g84Var);
                break;
            default:
                vkaVar.f(g84Var);
                break;
        }
    }

    @Override // e84
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
