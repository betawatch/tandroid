// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ug2 implements yq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((mob) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((mob) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // yq6
    public final void c(im8 im8Var) {
        if (this.c) {
            a(k());
        }
        this.e = im8Var;
    }

    @Override // yq6
    public final im8 j() {
        return (im8) this.e;
    }

    @Override // yq6
    public final long k() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((mob) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((im8) this.e).a == 1.0f ? dkc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // yq6
    public final boolean l() {
        return false;
    }
}
