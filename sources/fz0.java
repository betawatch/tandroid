// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fz0 implements sv7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public fz0(long j, int i) {
        x1f.p(((mj) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // sv7
    public final t3a D() {
        x1f.p(this.a != -1);
        return new ad0((fm4) this.c, this.a, (byte) 1);
    }

    public final dc4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        dc4 dc4Var = (dc4) this.c;
        return new dc4(dc4Var.a, dc4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((w40) ((pb3) this.d).r).getClass();
            synchronized (u40.s) {
                z = u40.u > 0;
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

    @Override // sv7
    public final void n0(long j) {
        long[] jArr = (long[]) ((u07) this.d).b;
        this.b = jArr[jhc.f(jArr, j, true)];
    }

    @Override // sv7
    public final long p(ic3 ic3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ fz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public fz0(pb3 pb3Var) {
        this.d = pb3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
