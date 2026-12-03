// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pg2 implements fq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((qmb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((qmb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // fq6
    public final void c(tk8 tk8Var) {
        if (this.c) {
            a(j());
        }
        this.e = tk8Var;
    }

    @Override // fq6
    public final tk8 i() {
        return (tk8) this.e;
    }

    @Override // fq6
    public final long j() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((qmb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((tk8) this.e).a == 1.0f ? gic.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // fq6
    public final boolean k() {
        return false;
    }
}
