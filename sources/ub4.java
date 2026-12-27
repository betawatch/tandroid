// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ub4 extends f23 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public ju e;

    public final void i(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void j(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long l();

    public final boolean m() {
        ju juVar = this.e;
        if (juVar == null) {
            return false;
        }
        qv3 qv3Var = (qv3) (juVar.isEmpty() ? null : juVar.removeFirst());
        if (qv3Var == null) {
            return false;
        }
        qv3Var.run();
        return true;
    }

    public abstract void shutdown();
}
