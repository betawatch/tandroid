// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class g64 extends ty2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public js e;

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
        js jsVar = this.e;
        if (jsVar == null) {
            return false;
        }
        hq3 hq3Var = (hq3) (jsVar.isEmpty() ? null : jsVar.removeFirst());
        if (hq3Var == null) {
            return false;
        }
        hq3Var.run();
        return true;
    }

    public abstract void shutdown();
}
