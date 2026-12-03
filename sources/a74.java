// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
