// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k11 implements t68 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public k11(long j, int i) {
        v2h.q(((gl) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // t68
    public final bga I() {
        v2h.q(this.a != -1);
        return new if0((us4) this.c, this.a, (byte) 1);
    }

    @Override // t68
    public final void Z0(long j) {
        long[] jArr = (long[]) ((ts4) this.d).b;
        this.b = jArr[ufe.f(jArr, j, true)];
    }

    public final ni4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        ni4 ni4Var = (ni4) this.c;
        return new ni4(ni4Var.a, ni4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((e70) ((nf3) this.d).r).getClass();
            synchronized (c70.s) {
                z = c70.u > 0;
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

    @Override // t68
    public final long s(og3 og3Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    public /* synthetic */ k11(Object obj, Object obj2, long j, long j2) {
        this.c = obj;
        this.d = obj2;
        this.a = j;
        this.b = j2;
    }

    public k11(nf3 nf3Var) {
        this.d = nf3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
