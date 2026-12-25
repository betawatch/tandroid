// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pf0 implements rf4 {
    public final /* synthetic */ byte a;
    public final yd8 b;
    public final y4b c;

    public pf0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new yd8(4);
                this.c = new y4b(-1, -1, "image/webp");
                break;
            default:
                this.b = new yd8(4);
                this.c = new y4b(-1, -1, "image/avif");
                break;
        }
    }

    @Override // rf4
    public final rf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // rf4
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte b = this.a;
        y4b y4bVar = this.c;
        switch (b) {
        }
        return y4bVar.b(sf4Var, u41Var);
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        byte b = this.a;
        yd8 yd8Var = this.b;
        switch (b) {
            case 0:
                vg3 vg3Var = (vg3) sf4Var;
                vg3Var.a(4, false);
                yd8Var.K(4);
                vg3Var.h(yd8Var.a, 0, 4, false);
                if (yd8Var.C() == 1718909296) {
                    yd8Var.K(4);
                    vg3Var.h(yd8Var.a, 0, 4, false);
                    if (yd8Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                yd8Var.K(4);
                vg3 vg3Var2 = (vg3) sf4Var;
                vg3Var2.h(yd8Var.a, 0, 4, false);
                if (yd8Var.C() == 1380533830) {
                    vg3Var2.a(4, false);
                    yd8Var.K(4);
                    vg3Var2.h(yd8Var.a, 0, 4, false);
                    if (yd8Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        byte b = this.a;
        y4b y4bVar = this.c;
        switch (b) {
            case 0:
                y4bVar.d(j, j2);
                break;
            default:
                y4bVar.d(j, j2);
                break;
        }
    }

    @Override // rf4
    public final List e() {
        byte b = this.a;
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        byte b = this.a;
        y4b y4bVar = this.c;
        switch (b) {
            case 0:
                y4bVar.f(tf4Var);
                break;
            default:
                y4bVar.f(tf4Var);
                break;
        }
    }

    @Override // rf4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
