// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ff2 implements mq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((xjb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // mq6
    public final void b(xk8 xk8Var) {
        if (this.c) {
            a(q());
        }
        this.e = xk8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((xjb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // mq6
    public final xk8 j() {
        return (xk8) this.e;
    }

    @Override // mq6
    public final long q() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((xjb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((xk8) this.e).a == 1.0f ? pjf.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // mq6
    public final boolean s() {
        return false;
    }
}
