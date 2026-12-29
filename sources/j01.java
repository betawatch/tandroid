// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j01 implements r18 {
    public long a;
    public long b;
    public Object c;
    public Object d;

    public j01(long j, int i) {
        wyh.q(((tk) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // r18
    public final void M0(long j) {
        long[] jArr = (long[]) ((kf4) this.d).b;
        this.b = jArr[lbf.f(jArr, j, true)];
    }

    @Override // r18
    public final b9a U() {
        wyh.q(this.a != -1);
        return new pe0((zo4) this.c, this.a, (byte) 1);
    }

    public final we4 a(int i, long j) {
        boolean z = j != 0 && j == this.a;
        for (int i2 : (int[]) this.d) {
            z |= i2 == i;
        }
        we4 we4Var = (we4) this.c;
        return new we4(we4Var.a, we4Var.b, z ? "opened" : "neighbour");
    }

    public final void b(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((p60) ((sc3) this.d).r).getClass();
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

    @Override // r18
    public final long i(td3 td3Var) {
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

    public j01(sc3 sc3Var) {
        this.d = sc3Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
