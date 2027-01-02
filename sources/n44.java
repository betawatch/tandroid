// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class n44 extends xw2 {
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
        rp3 rp3Var = (rp3) (wtVar.isEmpty() ? null : wtVar.removeFirst());
        if (rp3Var == null) {
            return false;
        }
        rp3Var.run();
        return true;
    }

    public abstract void shutdown();
}
