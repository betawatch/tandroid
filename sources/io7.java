// default package

import android.util.Pair;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class io7 implements aaa {
    public final long[] a;
    public final long[] b;
    public final long c;

    public io7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? spc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = spc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // aaa
    public final long a(long j) {
        return spc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // aaa
    public final long b() {
        return -1L;
    }

    @Override // aaa
    public final long c() {
        return 0L;
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
        Pair i = i(spc.i0(spc.j(j, 0L, this.c)), this.b, this.a);
        x9a x9aVar = new x9a(spc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new u9a(x9aVar, x9aVar);
    }

    @Override // aaa
    public final int g() {
        return -2147483647;
    }

    @Override // v9a
    public final long h() {
        return this.c;
    }
}
