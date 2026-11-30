// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class k54 extends ay2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public ks e;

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
        ks ksVar = this.e;
        if (ksVar == null) {
            return false;
        }
        np3 np3Var = (np3) (ksVar.isEmpty() ? null : ksVar.removeFirst());
        if (np3Var == null) {
            return false;
        }
        np3Var.run();
        return true;
    }

    public abstract void shutdown();
}
