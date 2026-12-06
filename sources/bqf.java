// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bqf extends xof implements Runnable {
    public final Runnable n;

    public bqf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // xof
    public final String a() {
        return xg4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (xof.f.f(this, null, new qof(e))) {
                xof.g(this);
            }
            throw e;
        }
    }
}
