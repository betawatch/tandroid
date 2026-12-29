// default package

import android.util.Pair;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ho7 implements g9a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public ho7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? lbf.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = lbf.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // g9a
    public final long a() {
        return -1L;
    }

    @Override // g9a
    public final long b(long j) {
        return lbf.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // g9a
    public final long c() {
        return 0L;
    }

    @Override // b9a
    public final boolean d() {
        return true;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        Pair i = i(lbf.n0(lbf.k(j, 0L, this.c)), this.b, this.a);
        d9a d9aVar = new d9a(lbf.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new a9a(d9aVar, d9aVar);
    }

    @Override // g9a
    public final int g() {
        return -2147483647;
    }

    @Override // b9a
    public final long h() {
        return this.c;
    }
}
