// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c01 implements wz7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public c01(long j, int i) {
        o7f.p(((hk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // wz7
    public final void T(long j) {
        long[] jArr = (long[]) ((x37) this.d).b;
        this.b = jArr[smc.f(jArr, j, true)];
    }

    public final fe4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        fe4 fe4Var = (fe4) this.c;
        return new fe4(fe4Var.a, fe4Var.b, z ? "opened" : "neighbour");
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

    @Override // wz7
    public final long g(yd3 yd3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // wz7
    public final a8a j() {
        o7f.p(this.a != -1);
        return new zd0((eo4) this.c, this.a, (byte) 1);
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
