// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rz0 implements iw7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public rz0(long j, int i) {
        v2f.p(((uj) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // iw7
    public final j4a D() {
        v2f.p(this.a != -1);
        return new nd0((ym4) this.c, this.a, (byte) 1);
    }

    public final wc4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        wc4 wc4Var = (wc4) this.c;
        return new wc4(wc4Var.a, wc4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((j50) ((ic3) this.d).r).getClass();
            synchronized (h50.s) {
                z = h50.u > 0;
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

    @Override // iw7
    public final long o(bd3 bd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // iw7
    public final void p0(long j) {
        long[] jArr = (long[]) ((m17) this.d).b;
        this.b = jArr[gic.f(jArr, j, true)];
    }

    public /* synthetic */ rz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public rz0(ic3 ic3Var) {
        this.d = ic3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
