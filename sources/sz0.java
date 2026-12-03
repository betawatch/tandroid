// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sz0 implements jw7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public sz0(long j, int i) {
        v2f.p(((vj) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // jw7
    public final k4a D() {
        v2f.p(this.a != -1);
        return new od0((zm4) this.c, this.a, (byte) 1);
    }

    public final xc4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        xc4 xc4Var = (xc4) this.c;
        return new xc4(xc4Var.a, xc4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((k50) ((jc3) this.d).r).getClass();
            synchronized (i50.s) {
                z = i50.u > 0;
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

    @Override // jw7
    public final long o(cd3 cd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // jw7
    public final void p0(long j) {
        long[] jArr = (long[]) ((o17) this.d).b;
        this.b = jArr[hic.f(jArr, j, true)];
    }

    public /* synthetic */ sz0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public sz0(jc3 jc3Var) {
        this.d = jc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
