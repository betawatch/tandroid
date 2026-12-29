// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uqe extends i4a implements Runnable {
    public final long f;

    public uqe(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override // b2, w26
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        qkh.b(this.d);
        i(new tqe("Timed out waiting for " + this.f + " ms", this));
    }
}
