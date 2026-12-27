// default package

import android.util.Pair;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rt7 implements gga {
    public final long[] a;
    public final long[] b;
    public final long c;

    public rt7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ufe.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = ufe.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // gga
    public final long a() {
        return -1L;
    }

    @Override // gga
    public final long b() {
        return 0L;
    }

    @Override // bga
    public final boolean c() {
        return true;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    @Override // bga
    public final aga e(long j) {
        Pair i = i(ufe.n0(ufe.k(j, 0L, this.c)), this.b, this.a);
        dga dgaVar = new dga(ufe.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new aga(dgaVar, dgaVar);
    }

    @Override // gga
    public final long f(long j) {
        return ufe.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // gga
    public final int g() {
        return -2147483647;
    }

    @Override // bga
    public final long h() {
        return this.c;
    }
}
