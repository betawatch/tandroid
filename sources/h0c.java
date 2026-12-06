// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h0c extends l1a implements Runnable {
    public final long f;

    public h0c(long j, bz2 bz2Var) {
        super(bz2Var, bz2Var.getContext());
        this.f = j;
    }

    @Override // c2, f06
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        tqe.b(this.d);
        i(new g0c("Timed out waiting for " + this.f + " ms", this));
    }
}
