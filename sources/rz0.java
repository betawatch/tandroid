// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rz0 implements jw7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public rz0(long j, int i) {
        w2f.p(((uj) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // jw7
    public final k4a D() {
        w2f.p(this.a != -1);
        return new nd0((zm4) this.c, this.a, (byte) 1);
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

    @Override // jw7
    public final long o(bd3 bd3Var) {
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
        long[] jArr = (long[]) ((n17) this.d).b;
        this.b = jArr[hic.f(jArr, j, true)];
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
