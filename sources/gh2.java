// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gh2 implements xs6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((pqb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // xs6
    public final void b(fo8 fo8Var) {
        if (this.c) {
            a(f());
        }
        this.e = fo8Var;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        ((pqb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // xs6
    public final fo8 e() {
        return (fo8) this.e;
    }

    @Override // xs6
    public final long f() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((pqb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((fo8) this.e).a == 1.0f ? gmc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // xs6
    public final boolean g() {
        return false;
    }
}
