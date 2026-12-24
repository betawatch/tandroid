// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nj2 implements i07 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((f1c) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // i07
    public final void b(ow8 ow8Var) {
        if (this.c) {
            a(p());
        }
        this.e = ow8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((f1c) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // i07
    public final ow8 j() {
        return (ow8) this.e;
    }

    @Override // i07
    public final long p() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((f1c) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((ow8) this.e).a == 1.0f ? ayc.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // i07
    public final boolean s() {
        return false;
    }
}
