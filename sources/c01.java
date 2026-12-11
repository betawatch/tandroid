// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c01 implements ry7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public c01(long j, int i) {
        g5f.p(((gk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // ry7
    public final q6a C() {
        g5f.p(this.a != -1);
        return new yd0((nn4) this.c, this.a, (byte) 1);
    }

    public final od4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        od4 od4Var = (od4) this.c;
        return new od4(od4Var.a, od4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((u50) ((qc3) this.d).r).getClass();
            synchronized (s50.s) {
                z = s50.u > 0;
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

    @Override // ry7
    public final void h0(long j) {
        long[] jArr = (long[]) ((w27) this.d).b;
        this.b = jArr[nkc.f(jArr, j, true)];
    }

    @Override // ry7
    public final long o(kd3 kd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ c01(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public c01(qc3 qc3Var) {
        this.d = qc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
