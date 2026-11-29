// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tz0 implements qt7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public tz0(long j, int i) {
        kze.p(((nk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // qt7
    public final s1a D() {
        kze.p(this.a != -1);
        return new qd0((kl4) this.c, this.a, (byte) 1);
    }

    public final ib4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        ib4 ib4Var = (ib4) this.c;
        return new ib4(ib4Var.a, ib4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((m50) ((rb3) this.d).r).getClass();
            synchronized (k50.s) {
                z = k50.u > 0;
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

    @Override // qt7
    public final long p(kc3 kc3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // qt7
    public final void p0(long j) {
        long[] jArr = (long[]) ((nz6) this.d).b;
        this.b = jArr[ifc.f(jArr, j, true)];
    }

    public /* synthetic */ tz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public tz0(rb3 rb3Var) {
        this.d = rb3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
