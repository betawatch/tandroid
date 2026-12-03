// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lyb extends tz9 implements Runnable {
    public final long f;

    public lyb(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override // c2, pz5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        zoe.b(this.d);
        i(new kyb("Timed out waiting for " + this.f + " ms", this));
    }
}
