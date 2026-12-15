// default package

import android.net.Uri;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class awa extends l2c {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final cif o;
    public final nz6 p;
    public final hz6 q;

    static {
        az6 az6Var = new az6();
        az6Var.a = "SinglePeriodTimeline";
        az6Var.b = Uri.EMPTY;
        az6Var.a();
    }

    public awa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, cif cifVar, nz6 nz6Var, hz6 hz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = cifVar;
        nz6Var.getClass();
        this.p = nz6Var;
        this.q = hz6Var;
    }

    @Override // l2c
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // l2c
    public final i2c f(int i, i2c i2cVar, boolean z) {
        o7f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        i2cVar.h(null, obj, 0, this.h, j, false);
        return i2cVar;
    }

    @Override // l2c
    public final int h() {
        return 1;
    }

    @Override // l2c
    public final Object l(int i) {
        o7f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // l2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k2c m(int i, k2c k2cVar, long j) {
        long j2;
        o7f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            k2cVar.b(k2c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return k2cVar;
        }
        j2 = j3;
        k2cVar.b(k2c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return k2cVar;
    }

    @Override // l2c
    public final int o() {
        return 1;
    }
}
