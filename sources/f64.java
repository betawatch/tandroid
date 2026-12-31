// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class f64 extends xx2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public wt e;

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
        wt wtVar = this.e;
        if (wtVar == null) {
            return false;
        }
        ar3 ar3Var = (ar3) (wtVar.isEmpty() ? null : wtVar.removeFirst());
        if (ar3Var == null) {
            return false;
        }
        ar3Var.run();
        return true;
    }

    public abstract void shutdown();
}
