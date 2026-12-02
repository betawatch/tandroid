// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pg2 implements gq6 {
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

    @Override // gq6
    public final void c(uk8 uk8Var) {
        if (this.c) {
            a(j());
        }
        this.e = uk8Var;
    }

    @Override // gq6
    public final uk8 i() {
        return (uk8) this.e;
    }

    @Override // gq6
    public final long j() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((rmb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((uk8) this.e).a == 1.0f ? hic.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // gq6
    public final boolean k() {
        return false;
    }
}
