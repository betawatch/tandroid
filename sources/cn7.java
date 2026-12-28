// default package

import android.util.Pair;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cn7 implements l7a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public cn7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? t7f.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = t7f.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // l7a
    public final long a() {
        return -1L;
    }

    @Override // l7a
    public final long b(long j) {
        return t7f.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // l7a
    public final long c() {
        return 0L;
    }

    @Override // f7a
    public final boolean d() {
        return true;
    }

    @Override // f7a
    public final boolean e() {
        return false;
    }

    @Override // f7a
    public final e7a f(long j) {
        Pair i = i(t7f.n0(t7f.k(j, 0L, this.c)), this.b, this.a);
        h7a h7aVar = new h7a(t7f.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new e7a(h7aVar, h7aVar);
    }

    @Override // l7a
    public final int g() {
        return -2147483647;
    }

    @Override // f7a
    public final long h() {
        return this.c;
    }
}
