// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class jf2 implements oo6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((skb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((skb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // oo6
    public final void c(yi8 yi8Var) {
        if (this.c) {
            a(g());
        }
        this.e = yi8Var;
    }

    @Override // oo6
    public final yi8 f() {
        return (yi8) this.e;
    }

    @Override // oo6
    public final long g() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((skb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((yi8) this.e).a == 1.0f ? egc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // oo6
    public final boolean h() {
        return false;
    }
}
