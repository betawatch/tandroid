// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j01 implements a08 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public j01(long j, int i) {
        evh.q(((tk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // a08
    public final void L0(long j) {
        long[] jArr = (long[]) ((jf4) this.d).b;
        this.b = jArr[t7f.f(jArr, j, true)];
    }

    @Override // a08
    public final f7a U() {
        evh.q(this.a != -1);
        return new pe0((yo4) this.c, this.a, (byte) 1);
    }

    public final ve4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        ve4 ve4Var = (ve4) this.c;
        return new ve4(ve4Var.a, ve4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((p60) ((rc3) this.d).r).getClass();
            synchronized (n60.s) {
                z = n60.u > 0;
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

    @Override // a08
    public final long i(sd3 sd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ j01(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public j01(rc3 rc3Var) {
        this.d = rc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
