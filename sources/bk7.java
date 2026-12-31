// default package

import android.util.Pair;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bk7 implements f3a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public bk7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? pjf.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = pjf.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // f3a
    public final long a(long j) {
        return pjf.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // f3a
    public final long b() {
        return -1L;
    }

    @Override // f3a
    public final long c() {
        return 0L;
    }

    @Override // a3a
    public final boolean d() {
        return true;
    }

    @Override // a3a
    public final boolean e() {
        return false;
    }

    @Override // a3a
    public final z2a f(long j) {
        Pair i = i(pjf.n0(pjf.k(j, 0L, this.c)), this.b, this.a);
        c3a c3aVar = new c3a(pjf.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new z2a(c3aVar, c3aVar);
    }

    @Override // f3a
    public final int g() {
        return -2147483647;
    }

    @Override // a3a
    public final long h() {
        return this.c;
    }
}
