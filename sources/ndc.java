// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ndc extends nca implements Runnable {
    public final long f;

    public ndc(long j, x13 x13Var) {
        super(x13Var, x13Var.getContext());
        this.f = j;
    }

    @Override // b2, v86
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        t6f.b(this.d);
        i(new mdc("Timed out waiting for " + this.f + " ms", this));
    }
}
