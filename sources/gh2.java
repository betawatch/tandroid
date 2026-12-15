// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gh2 implements at6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((arb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // at6
    public final void b(jo8 jo8Var) {
        if (this.c) {
            a(f());
        }
        this.e = jo8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((arb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // at6
    public final jo8 e() {
        return (jo8) this.e;
    }

    @Override // at6
    public final long f() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((arb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((jo8) this.e).a == 1.0f ? pmc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // at6
    public final boolean g() {
        return false;
    }
}
