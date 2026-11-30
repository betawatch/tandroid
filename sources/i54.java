// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class i54 extends yx2 {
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
        kp3 kp3Var = (kp3) (ksVar.isEmpty() ? null : ksVar.removeFirst());
        if (kp3Var == null) {
            return false;
        }
        kp3Var.run();
        return true;
    }

    public abstract void shutdown();
}
