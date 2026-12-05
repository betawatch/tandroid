// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class a74 extends mz2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public xs e;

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
        xs xsVar = this.e;
        if (xsVar == null) {
            return false;
        }
        cr3 cr3Var = (cr3) (xsVar.isEmpty() ? null : xsVar.removeFirst());
        if (cr3Var == null) {
            return false;
        }
        cr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
