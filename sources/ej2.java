// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ej2 implements a07 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    @Override // a07
    public final void a(jw8 jw8Var) {
        if (this.c) {
            b(o());
        }
        this.e = jw8Var;
    }

    public final void b(long j) {
        this.a = j;
        if (this.c) {
            ((y0c) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((y0c) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // a07
    public final jw8 k() {
        return (jw8) this.e;
    }

    @Override // a07
    public final long o() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((y0c) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((jw8) this.e).a == 1.0f ? ghe.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // a07
    public final boolean q() {
        return false;
    }
}
