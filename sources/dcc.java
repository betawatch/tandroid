// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dcc extends nba implements Runnable {
    public final long f;

    public dcc(long j, v13 v13Var) {
        super(v13Var, v13Var.getContext());
        this.f = j;
    }

    @Override // b2, s86
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        p5f.b(this.d);
        i(new ccc("Timed out waiting for " + this.f + " ms", this));
    }
}
