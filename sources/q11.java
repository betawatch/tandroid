// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q11 implements v78 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public q11(long j, int i) {
        alf.q(((il) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    public final vi4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        vi4 vi4Var = (vi4) this.c;
        return new vi4(vi4Var.a, vi4Var.b, z ? "opened" : "neighbour");
    }

    @Override // v78
    public final void a1(long j) {
        long[] jArr = (long[]) ((ct4) this.d).b;
        this.b = jArr[ayc.f(jArr, j, true)];
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((g70) ((wf3) this.d).r).getClass();
            synchronized (e70.s) {
                z = e70.u > 0;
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

    @Override // v78
    public final iha f0() {
        alf.q(this.a != -1);
        return new kf0((dt4) this.c, this.a, (byte) 1);
    }

    @Override // v78
    public final long u(xg3 xg3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ q11(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public q11(wf3 wf3Var) {
        this.d = wf3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
