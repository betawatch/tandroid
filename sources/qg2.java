// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qg2 implements hq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((rmb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((rmb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // hq6
    public final void c(uk8 uk8Var) {
        if (this.c) {
            a(j());
        }
        this.e = uk8Var;
    }

    @Override // hq6
    public final uk8 i() {
        return (uk8) this.e;
    }

    @Override // hq6
    public final long j() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((rmb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((uk8) this.e).a == 1.0f ? hic.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // hq6
    public final boolean k() {
        return false;
    }
}
