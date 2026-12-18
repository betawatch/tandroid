// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ji2 implements xy6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((dzb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // xy6
    public final void b(bv8 bv8Var) {
        if (this.c) {
            a(p());
        }
        this.e = bv8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((dzb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // xy6
    public final bv8 j() {
        return (bv8) this.e;
    }

    @Override // xy6
    public final long p() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((dzb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((bv8) this.e).a == 1.0f ? ovc.X(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // xy6
    public final boolean r() {
        return false;
    }
}
