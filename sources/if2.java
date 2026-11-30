// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class if2 implements mn6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((ljb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((ljb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // mn6
    public final void c(qh8 qh8Var) {
        if (this.c) {
            a(g());
        }
        this.e = qh8Var;
    }

    @Override // mn6
    public final qh8 f() {
        return (qh8) this.e;
    }

    @Override // mn6
    public final long g() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((ljb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((qh8) this.e).a == 1.0f ? xec.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // mn6
    public final boolean h() {
        return false;
    }
}
