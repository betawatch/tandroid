// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cg2 implements np6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((xlb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((xlb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // np6
    public final void c(ck8 ck8Var) {
        if (this.c) {
            a(j());
        }
        this.e = ck8Var;
    }

    @Override // np6
    public final ck8 i() {
        return (ck8) this.e;
    }

    @Override // np6
    public final long j() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((xlb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((ck8) this.e).a == 1.0f ? jhc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // np6
    public final boolean k() {
        return false;
    }
}
