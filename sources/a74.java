// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
