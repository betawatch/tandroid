// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gh2 implements eu6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((itb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // eu6
    public final void b(bq8 bq8Var) {
        if (this.c) {
            a(g());
        }
        this.e = bq8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((itb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // eu6
    public final bq8 f() {
        return (bq8) this.e;
    }

    @Override // eu6
    public final long g() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((itb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((bq8) this.e).a == 1.0f ? spc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // eu6
    public final boolean h() {
        return false;
    }
}
