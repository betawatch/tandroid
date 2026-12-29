// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sg2 implements ju6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((irb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((irb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // ju6
    public final void c(rp8 rp8Var) {
        if (this.c) {
            a(o());
        }
        this.e = rp8Var;
    }

    @Override // ju6
    public final rp8 j() {
        return (rp8) this.e;
    }

    @Override // ju6
    public final long o() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((irb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((rp8) this.e).a == 1.0f ? lbf.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // ju6
    public final boolean s() {
        return false;
    }
}
