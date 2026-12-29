// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class g84 extends mz2 {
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
        qs3 qs3Var = (qs3) (vtVar.isEmpty() ? null : vtVar.removeFirst());
        if (qs3Var == null) {
            return false;
        }
        qs3Var.run();
        return true;
    }

    public abstract void shutdown();
}
