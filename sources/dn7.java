// default package

import android.util.Pair;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dn7 implements c8a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public dn7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? nmc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = nmc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // c8a
    public final long a() {
        return -1L;
    }

    @Override // c8a
    public final long b() {
        return 0L;
    }

    @Override // c8a
    public final long c(long j) {
        return nmc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // x7a
    public final boolean d() {
        return true;
    }

    @Override // x7a
    public final boolean e() {
        return false;
    }

    @Override // x7a
    public final w7a f(long j) {
        Pair i = i(nmc.i0(nmc.j(j, 0L, this.c)), this.b, this.a);
        z7a z7aVar = new z7a(nmc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new w7a(z7aVar, z7aVar);
    }

    @Override // c8a
    public final int g() {
        return -2147483647;
    }

    @Override // x7a
    public final long h() {
        return this.c;
    }
}
