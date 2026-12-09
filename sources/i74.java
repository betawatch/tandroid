// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class i74 extends wz2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public jt e;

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
        jt jtVar = this.e;
        if (jtVar == null) {
            return false;
        }
        kr3 kr3Var = (kr3) (jtVar.isEmpty() ? null : jtVar.removeFirst());
        if (kr3Var == null) {
            return false;
        }
        kr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
