// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class al2 implements ky9 {
    public final ky9 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ bl2 d;

    public al2(bl2 bl2Var, ky9 ky9Var, boolean z) {
        this.d = bl2Var;
        this.a = ky9Var;
        this.b = z;
    }

    @Override // ky9
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // ky9
    public final void g() {
        this.a.g();
    }

    @Override // ky9
    public final boolean i() {
        return !this.d.b() && this.a.i();
    }

    @Override // ky9
    public final int m(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override // ky9
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        bl2 bl2Var = this.d;
        if (bl2Var.b()) {
            return -3;
        }
        if (this.c) {
            sb3Var.setFlags(4);
            return -4;
        }
        long s = bl2Var.s();
        int p = this.a.p(em4Var, sb3Var, i);
        if (bl2Var.h != -9223372036854775807L && p != -3) {
            bl2Var.h = -9223372036854775807L;
        }
        if (p != -5) {
            long j = bl2Var.r;
            if (j == Long.MIN_VALUE || ((p != -4 || sb3Var.e < j) && !(p == -3 && s == Long.MIN_VALUE && !sb3Var.d))) {
                return p;
            }
            sb3Var.clear();
            sb3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = bl2Var.n;
        long j3 = bl2Var.r;
        er4 er4Var = (er4) em4Var.c;
        er4Var.getClass();
        int i2 = er4Var.S;
        int i3 = er4Var.R;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            dr4 a = er4Var.a();
            a.Q = i3;
            a.R = i2;
            em4Var.c = new er4(a);
        }
        return -5;
    }
}
