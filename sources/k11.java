// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k11 implements q78 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public k11(long j, int i) {
        i4h.q(((gl) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // q78
    public final aha I() {
        i4h.q(this.a != -1);
        return new if0((vs4) this.c, this.a, (byte) 1);
    }

    public final oi4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        oi4 oi4Var = (oi4) this.c;
        return new oi4(oi4Var.a, oi4Var.b, z ? "opened" : "neighbour");
    }

    @Override // q78
    public final void a1(long j) {
        long[] jArr = (long[]) ((us4) this.d).b;
        this.b = jArr[ghe.f(jArr, j, true)];
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((e70) ((of3) this.d).r).getClass();
            synchronized (c70.s) {
                z = c70.u > 0;
            }
            if (!z) {
                this.a = 200 + elapsedRealtime;
            }
        }
        long j = this.a;
        if (j == -9223372036854775807L || elapsedRealtime < j) {
            this.b = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.c;
        this.c = null;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
        throw exc3;
    }

    @Override // q78
    public final long s(pg3 pg3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ k11(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public k11(of3 of3Var) {
        this.d = of3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
