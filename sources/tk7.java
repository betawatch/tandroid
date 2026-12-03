// default package

import android.util.Pair;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tk7 implements p4a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public tk7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? hic.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = hic.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // p4a
    public final long a() {
        return -1L;
    }

    @Override // p4a
    public final long b() {
        return 0L;
    }

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        Pair i = i(hic.i0(hic.j(j, 0L, this.c)), this.b, this.a);
        m4a m4aVar = new m4a(hic.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new j4a(m4aVar, m4aVar);
    }

    @Override // p4a
    public final long f(long j) {
        return hic.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // p4a
    public final int g() {
        return -2147483647;
    }

    @Override // k4a
    public final long h() {
        return this.c;
    }
}
