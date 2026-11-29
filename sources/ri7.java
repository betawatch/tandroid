// default package

import android.util.Pair;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ri7 implements x1a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public ri7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ifc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = ifc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // x1a
    public final long a() {
        return -1L;
    }

    @Override // x1a
    public final long b() {
        return 0L;
    }

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
        Pair i = i(ifc.i0(ifc.j(j, 0L, this.c)), this.b, this.a);
        u1a u1aVar = new u1a(ifc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new r1a(u1aVar, u1aVar);
    }

    @Override // x1a
    public final long f(long j) {
        return ifc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // x1a
    public final int g() {
        return -2147483647;
    }

    @Override // s1a
    public final long h() {
        return this.c;
    }
}
