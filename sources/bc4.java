// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class bc4 extends n23 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public lu e;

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
        lu luVar = this.e;
        if (luVar == null) {
            return false;
        }
        wv3 wv3Var = (wv3) (luVar.isEmpty() ? null : luVar.removeFirst());
        if (wv3Var == null) {
            return false;
        }
        wv3Var.run();
        return true;
    }

    public abstract void shutdown();
}
