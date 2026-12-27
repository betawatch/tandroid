// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class tb4 extends e23 {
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
        pv3 pv3Var = (pv3) (juVar.isEmpty() ? null : juVar.removeFirst());
        if (pv3Var == null) {
            return false;
        }
        pv3Var.run();
        return true;
    }

    public abstract void shutdown();
}
