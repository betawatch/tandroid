// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uy0 implements gt7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public uy0(long j, int i) {
        yye.p(((mj) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // gt7
    public final k1a C() {
        yye.p(this.a != -1);
        return new qc0((cl4) this.c, this.a, (byte) 1);
    }

    public final bb4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        bb4 bb4Var = (bb4) this.c;
        return new bb4(bb4Var.a, bb4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((m40) ((sa3) this.d).r).getClass();
            synchronized (k40.s) {
                z = k40.u > 0;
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

    @Override // gt7
    public final long p(lb3 lb3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // gt7
    public final void p0(long j) {
        long[] jArr = (long[]) ((th2) this.d).b;
        this.b = jArr[xec.f(jArr, j, true)];
    }

    public /* synthetic */ uy0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public uy0(sa3 sa3Var) {
        this.d = sa3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
