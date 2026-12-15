// default package

import android.util.Pair;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gn7 implements f8a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public gn7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? smc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = smc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // f8a
    public final long a() {
        return -1L;
    }

    @Override // f8a
    public final long b() {
        return 0L;
    }

    @Override // f8a
    public final long c(long j) {
        return smc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        Pair i = i(smc.i0(smc.j(j, 0L, this.c)), this.b, this.a);
        c8a c8aVar = new c8a(smc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new z7a(c8aVar, c8aVar);
    }

    @Override // f8a
    public final int g() {
        return -2147483647;
    }

    @Override // a8a
    public final long h() {
        return this.c;
    }
}
