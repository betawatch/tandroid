// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class el2 implements y2a {
    public final y2a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ fl2 d;

    public el2(fl2 fl2Var, y2a y2aVar, boolean z) {
        this.d = fl2Var;
        this.a = y2aVar;
        this.b = z;
    }

    @Override // y2a
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // y2a
    public final boolean d() {
        return !this.d.a() && this.a.d();
    }

    @Override // y2a
    public final void e() {
        this.a.e();
    }

    @Override // y2a
    public final int o(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override // y2a
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        fl2 fl2Var = this.d;
        if (fl2Var.a()) {
            return -3;
        }
        boolean z = fl2Var.x;
        y2a y2aVar = this.a;
        if (z) {
            int p = y2aVar.p(ey3Var, xb3Var, i);
            if (p != -5) {
                return p;
            }
            fl2.e(ey3Var, fl2Var.r, fl2Var.s);
            return -5;
        }
        if (this.c) {
            xb3Var.setFlags(4);
            return -4;
        }
        long u = fl2Var.u();
        int p2 = y2aVar.p(ey3Var, xb3Var, i);
        if (fl2Var.n != -9223372036854775807L && p2 != -3) {
            fl2Var.n = -9223372036854775807L;
        }
        if (p2 == -5) {
            fl2.e(ey3Var, fl2Var.r, fl2Var.s);
            return -5;
        }
        long j = fl2Var.s;
        if (j == Long.MIN_VALUE || ((p2 != -4 || xb3Var.e < j) && !(p2 == -3 && u == Long.MIN_VALUE && !xb3Var.d))) {
            return p2;
        }
        xb3Var.clear();
        xb3Var.setFlags(4);
        this.c = true;
        return -4;
    }
}
