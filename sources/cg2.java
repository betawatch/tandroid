// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
