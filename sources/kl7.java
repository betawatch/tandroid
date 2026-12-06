// default package

import android.util.Pair;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kl7 implements h6a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public kl7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? dkc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = dkc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // h6a
    public final long a() {
        return -1L;
    }

    @Override // h6a
    public final long b() {
        return 0L;
    }

    @Override // c6a
    public final boolean c() {
        return true;
    }

    @Override // c6a
    public final boolean d() {
        return false;
    }

    @Override // h6a
    public final long e(long j) {
        return dkc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // c6a
    public final b6a f(long j) {
        Pair i = i(dkc.i0(dkc.j(j, 0L, this.c)), this.b, this.a);
        e6a e6aVar = new e6a(dkc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new b6a(e6aVar, e6aVar);
    }

    @Override // h6a
    public final int g() {
        return -2147483647;
    }

    @Override // c6a
    public final long h() {
        return this.c;
    }
}
