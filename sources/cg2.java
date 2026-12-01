// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cg2 implements mp6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((ylb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((ylb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // mp6
    public final void c(ek8 ek8Var) {
        if (this.c) {
            a(j());
        }
        this.e = ek8Var;
    }

    @Override // mp6
    public final ek8 i() {
        return (ek8) this.e;
    }

    @Override // mp6
    public final long j() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((ylb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((ek8) this.e).a == 1.0f ? mhc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // mp6
    public final boolean k() {
        return false;
    }
}
