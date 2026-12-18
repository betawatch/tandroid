// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q01 implements g68 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public q01(long j, int i) {
        nif.q(((ik) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // g68
    public final sfa N() {
        nif.q(this.a != -1);
        return new ke0((wr4) this.c, this.a, (byte) 1);
    }

    public final rh4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        rh4 rh4Var = (rh4) this.c;
        return new rh4(rh4Var.a, rh4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((g60) ((te3) this.d).r).getClass();
            synchronized (e60.s) {
                z = e60.u > 0;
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

    @Override // g68
    public final void m1(long j) {
        long[] jArr = (long[]) ((o97) this.d).a;
        this.b = jArr[ovc.f(jArr, j, true)];
    }

    @Override // g68
    public final long u(tf3 tf3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ q01(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public q01(te3 te3Var) {
        this.d = te3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
