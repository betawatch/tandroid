// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lj2 implements tz6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((yzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // tz6
    public final void b(ov8 ov8Var) {
        if (this.c) {
            a(p());
        }
        this.e = ov8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((yzb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // tz6
    public final ov8 j() {
        return (ov8) this.e;
    }

    @Override // tz6
    public final long p() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((yzb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((ov8) this.e).a == 1.0f ? swc.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // tz6
    public final boolean s() {
        return false;
    }
}
