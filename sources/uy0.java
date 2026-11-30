// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uy0 implements ou7 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public uy0(long j, int i) {
        u0f.p(((nj) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // ou7
    public final r2a D() {
        u0f.p(this.a != -1);
        return new qc0((hl4) this.c, this.a, (byte) 1);
    }

    public final hb4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        hb4 hb4Var = (hb4) this.c;
        return new hb4(hb4Var.a, hb4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((m40) ((va3) this.d).r).getClass();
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

    @Override // ou7
    public final long p(ob3 ob3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @Override // ou7
    public final void p0(long j) {
        long[] jArr = (long[]) ((uh2) this.d).b;
        this.b = jArr[egc.f(jArr, j, true)];
    }

    public /* synthetic */ uy0(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public uy0(va3 va3Var) {
        this.d = va3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
