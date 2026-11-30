// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sj2 implements jv9 {
    public final jv9 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ tj2 d;

    public sj2(tj2 tj2Var, jv9 jv9Var, boolean z) {
        this.d = tj2Var;
        this.a = jv9Var;
        this.b = z;
    }

    @Override // jv9
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // jv9
    public final void g() {
        this.a.g();
    }

    @Override // jv9
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        tj2 tj2Var = this.d;
        if (tj2Var.b()) {
            return -3;
        }
        if (this.c) {
            ba3Var.setFlags(4);
            return -4;
        }
        long t = tj2Var.t();
        int i2 = this.a.i(vn4Var, ba3Var, i);
        if (tj2Var.h != -9223372036854775807L && i2 != -3) {
            tj2Var.h = -9223372036854775807L;
        }
        if (i2 != -5) {
            long j = tj2Var.r;
            if (j == Long.MIN_VALUE || ((i2 != -4 || ba3Var.e < j) && !(i2 == -3 && t == Long.MIN_VALUE && !ba3Var.d))) {
                return i2;
            }
            ba3Var.clear();
            ba3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        long j2 = tj2Var.n;
        long j3 = tj2Var.r;
        ip4 ip4Var = (ip4) vn4Var.c;
        ip4Var.getClass();
        int i3 = ip4Var.S;
        int i4 = ip4Var.R;
        if (i4 != 0 || i3 != 0) {
            if (j2 != 0) {
                i4 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i3 = 0;
            }
            hp4 a = ip4Var.a();
            a.Q = i4;
            a.R = i3;
            vn4Var.c = new ip4(a);
        }
        return -5;
    }

    @Override // jv9
    public final boolean k() {
        return !this.d.b() && this.a.k();
    }

    @Override // jv9
    public final int o(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.o(j);
    }
}
