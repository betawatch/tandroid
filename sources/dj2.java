// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dj2 implements mz6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    @Override // mz6
    public final void a(jv8 jv8Var) {
        if (this.c) {
            b(o());
        }
        this.e = jv8Var;
    }

    public final void b(long j) {
        this.a = j;
        if (this.c) {
            ((rzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((rzb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // mz6
    public final jv8 k() {
        return (jv8) this.e;
    }

    @Override // mz6
    public final long o() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((rzb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((jv8) this.e).a == 1.0f ? ufe.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // mz6
    public final boolean q() {
        return false;
    }
}
