// default package

import android.util.Pair;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dm7 implements v6a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public dm7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? nkc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = nkc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // v6a
    public final long a() {
        return -1L;
    }

    @Override // v6a
    public final long b() {
        return 0L;
    }

    @Override // q6a
    public final boolean c() {
        return true;
    }

    @Override // q6a
    public final boolean d() {
        return false;
    }

    @Override // v6a
    public final long e(long j) {
        return nkc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // q6a
    public final p6a f(long j) {
        Pair i = i(nkc.i0(nkc.j(j, 0L, this.c)), this.b, this.a);
        s6a s6aVar = new s6a(nkc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new p6a(s6aVar, s6aVar);
    }

    @Override // v6a
    public final int g() {
        return -2147483647;
    }

    @Override // q6a
    public final long h() {
        return this.c;
    }
}
