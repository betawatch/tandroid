// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fg2 implements fo6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((vjb) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((vjb) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // fo6
    public final void c(zh8 zh8Var) {
        if (this.c) {
            a(g());
        }
        this.e = zh8Var;
    }

    @Override // fo6
    public final zh8 f() {
        return (zh8) this.e;
    }

    @Override // fo6
    public final long g() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((vjb) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((zh8) this.e).a == 1.0f ? ifc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // fo6
    public final boolean h() {
        return false;
    }
}
