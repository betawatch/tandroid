// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class f64 extends ty2 {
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
        gq3 gq3Var = (gq3) (jsVar.isEmpty() ? null : jsVar.removeFirst());
        if (gq3Var == null) {
            return false;
        }
        gq3Var.run();
        return true;
    }

    public abstract void shutdown();
}
