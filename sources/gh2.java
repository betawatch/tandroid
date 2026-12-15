// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gh2 implements ct6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((crb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // ct6
    public final void b(lo8 lo8Var) {
        if (this.c) {
            a(f());
        }
        this.e = lo8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((crb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // ct6
    public final lo8 e() {
        return (lo8) this.e;
    }

    @Override // ct6
    public final long f() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((crb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((lo8) this.e).a == 1.0f ? smc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // ct6
    public final boolean g() {
        return false;
    }
}
