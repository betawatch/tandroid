// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gh2 implements zs6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((wqb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // zs6
    public final void b(io8 io8Var) {
        if (this.c) {
            a(f());
        }
        this.e = io8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((wqb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // zs6
    public final io8 e() {
        return (io8) this.e;
    }

    @Override // zs6
    public final long f() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((wqb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((io8) this.e).a == 1.0f ? nmc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // zs6
    public final boolean g() {
        return false;
    }
}
