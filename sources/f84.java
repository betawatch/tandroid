// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class f84 extends kz2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public vt e;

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
        vt vtVar = this.e;
        if (vtVar == null) {
            return false;
        }
        ps3 ps3Var = (ps3) (vtVar.isEmpty() ? null : vtVar.removeFirst());
        if (ps3Var == null) {
            return false;
        }
        ps3Var.run();
        return true;
    }

    public abstract void shutdown();
}
