// default package

import android.util.Pair;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sk7 implements o4a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public sk7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? gic.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = gic.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // o4a
    public final long a() {
        return -1L;
    }

    @Override // o4a
    public final long b() {
        return 0L;
    }

    @Override // j4a
    public final boolean c() {
        return true;
    }

    @Override // j4a
    public final boolean d() {
        return false;
    }

    @Override // j4a
    public final i4a e(long j) {
        Pair i = i(gic.i0(gic.j(j, 0L, this.c)), this.b, this.a);
        l4a l4aVar = new l4a(gic.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new i4a(l4aVar, l4aVar);
    }

    @Override // o4a
    public final long f(long j) {
        return gic.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // o4a
    public final int g() {
        return -2147483647;
    }

    @Override // j4a
    public final long h() {
        return this.c;
    }
}
