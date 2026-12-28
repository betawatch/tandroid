// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rg2 implements ct6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((apb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((apb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // ct6
    public final void c(zn8 zn8Var) {
        if (this.c) {
            a(o());
        }
        this.e = zn8Var;
    }

    @Override // ct6
    public final zn8 j() {
        return (zn8) this.e;
    }

    @Override // ct6
    public final long o() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((apb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((zn8) this.e).a == 1.0f ? t7f.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // ct6
    public final boolean s() {
        return false;
    }
}
