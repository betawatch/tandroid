// default package

import android.util.Pair;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class en7 implements d8a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public en7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? pmc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = pmc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // d8a
    public final long a() {
        return -1L;
    }

    @Override // d8a
    public final long b() {
        return 0L;
    }

    @Override // d8a
    public final long c(long j) {
        return pmc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
        Pair i = i(pmc.i0(pmc.j(j, 0L, this.c)), this.b, this.a);
        a8a a8aVar = new a8a(pmc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new x7a(a8aVar, a8aVar);
    }

    @Override // d8a
    public final int g() {
        return -2147483647;
    }

    @Override // y7a
    public final long h() {
        return this.c;
    }
}
