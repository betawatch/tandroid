// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pg2 implements sq6 {
    public long a;
    public long b;
    public boolean c;
    public Object d;
    public Object e;

    public final void a(long j) {
        this.a = j;
        if (this.c) {
            ((eob) this.d).getClass();
            this.b = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.c) {
            return;
        }
        ((eob) this.d).getClass();
        this.b = SystemClock.elapsedRealtime();
        this.c = true;
    }

    @Override // sq6
    public final void c(bm8 bm8Var) {
        if (this.c) {
            a(j());
        }
        this.e = bm8Var;
    }

    @Override // sq6
    public final bm8 i() {
        return (bm8) this.e;
    }

    @Override // sq6
    public final long j() {
        long j = this.a;
        if (!this.c) {
            return j;
        }
        ((eob) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        return (((bm8) this.e).a == 1.0f ? wjc.T(elapsedRealtime) : elapsedRealtime * r6.c) + j;
    }

    @Override // sq6
    public final boolean k() {
        return false;
    }
}
