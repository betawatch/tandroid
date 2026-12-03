// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class a74 extends mz2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public ws e;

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
        ws wsVar = this.e;
        if (wsVar == null) {
            return false;
        }
        br3 br3Var = (br3) (wsVar.isEmpty() ? null : wsVar.removeFirst());
        if (br3Var == null) {
            return false;
        }
        br3Var.run();
        return true;
    }

    public abstract void shutdown();
}
