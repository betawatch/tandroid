// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rwd extends fca implements Runnable {
    public final long f;

    public rwd(long j, p13 p13Var) {
        super(p13Var, p13Var.getContext());
        this.f = j;
    }

    @Override // b2, n86
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        eqg.b(this.d);
        i(new qwd("Timed out waiting for " + this.f + " ms", this));
    }
}
