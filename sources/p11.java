// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p11 implements y68 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public p11(long j, int i) {
        tjf.q(((il) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // y68
    public final void Z0(long j) {
        long[] jArr = (long[]) ((at4) this.d).b;
        this.b = jArr[swc.f(jArr, j, true)];
    }

    public final ti4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        ti4 ti4Var = (ti4) this.c;
        return new ti4(ti4Var.a, ti4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((g70) ((uf3) this.d).r).getClass();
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

    @Override // y68
    public final iga e0() {
        tjf.q(this.a != -1);
        return new kf0((bt4) this.c, this.a, (byte) 1);
    }

    @Override // y68
    public final long u(vg3 vg3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ p11(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public p11(uf3 uf3Var) {
        this.d = uf3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
