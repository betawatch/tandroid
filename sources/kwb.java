// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kwb extends ay9 implements Runnable {
    public final long f;

    public kwb(long j, kx2 kx2Var) {
        super(kx2Var, kx2Var.getContext());
        this.f = j;
    }

    @Override // c2, wx5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        tme.b(this.d);
        i(new jwb("Timed out waiting for " + this.f + " ms", this));
    }
}
