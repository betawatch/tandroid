// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
