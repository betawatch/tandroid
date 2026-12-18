// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ua4 extends l13 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public lt e;

    public final void h(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void i(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long k();

    public final boolean l() {
        lt ltVar = this.e;
        if (ltVar == null) {
            return false;
        }
        pu3 pu3Var = (pu3) (ltVar.isEmpty() ? null : ltVar.removeFirst());
        if (pu3Var == null) {
            return false;
        }
        pu3Var.run();
        return true;
    }

    public abstract void shutdown();
}
