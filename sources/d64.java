// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class d64 extends vy2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public lt e;

    public final void f(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void g(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long h();

    public final boolean i() {
        lt ltVar = this.e;
        if (ltVar == null) {
            return false;
        }
        hq3 hq3Var = (hq3) (ltVar.isEmpty() ? null : ltVar.removeFirst());
        if (hq3Var == null) {
            return false;
        }
        hq3Var.run();
        return true;
    }

    public abstract void shutdown();
}
