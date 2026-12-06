// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class e74 extends rz2 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public ct e;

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
        ct ctVar = this.e;
        if (ctVar == null) {
            return false;
        }
        hr3 hr3Var = (hr3) (ctVar.isEmpty() ? null : ctVar.removeFirst());
        if (hr3Var == null) {
            return false;
        }
        hr3Var.run();
        return true;
    }

    public abstract void shutdown();
}
