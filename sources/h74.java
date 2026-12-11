// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class h74 extends tz2 {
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
        jr3 jr3Var = (jr3) (jtVar.isEmpty() ? null : jtVar.removeFirst());
        if (jr3Var == null) {
            return false;
        }
        jr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
