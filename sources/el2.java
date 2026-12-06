// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class el2 implements c0a {
    public final c0a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ fl2 d;

    public el2(fl2 fl2Var, c0a c0aVar, boolean z) {
        this.d = fl2Var;
        this.a = c0aVar;
        this.b = z;
    }

    @Override // c0a
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // c0a
    public final void f() {
        this.a.f();
    }

    @Override // c0a
    public final boolean i() {
        return !this.d.b() && this.a.i();
    }

    @Override // c0a
    public final int m(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override // c0a
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        fl2 fl2Var = this.d;
        if (fl2Var.b()) {
            return -3;
        }
        if (this.c) {
            wb3Var.setFlags(4);
            return -4;
        }
        long s = fl2Var.s();
        int q = this.a.q(xp4Var, wb3Var, i);
        if (fl2Var.h != -9223372036854775807L && q != -3) {
            fl2Var.h = -9223372036854775807L;
        }
        if (q != -5) {
            long j = fl2Var.r;
            if (j == Long.MIN_VALUE || ((q != -4 || wb3Var.e < j) && !(q == -3 && s == Long.MIN_VALUE && !wb3Var.d))) {
                return q;
            }
            wb3Var.clear();
            wb3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = fl2Var.n;
        long j3 = fl2Var.r;
        or4 or4Var = (or4) xp4Var.c;
        or4Var.getClass();
        int i2 = or4Var.S;
        int i3 = or4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            nr4 a = or4Var.a();
            a.Q = i3;
            a.R = i2;
            xp4Var.c = new or4(a);
        }
        return -5;
    }
}
