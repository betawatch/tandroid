// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c01 implements tz7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public c01(long j, int i) {
        k7f.p(((hk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // tz7
    public final void T(long j) {
        long[] jArr = (long[]) ((u37) this.d).b;
        this.b = jArr[nmc.f(jArr, j, true)];
    }

    public final ee4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        ee4 ee4Var = (ee4) this.c;
        return new ee4(ee4Var.a, ee4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((v50) ((ed3) this.d).r).getClass();
            synchronized (t50.s) {
                z = t50.u > 0;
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

    @Override // tz7
    public final long g(yd3 yd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // tz7
    public final x7a j() {
        k7f.p(this.a != -1);
        return new zd0((do4) this.c, this.a, (byte) 1);
    }

    public /* synthetic */ c01(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public c01(ed3 ed3Var) {
        this.d = ed3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
