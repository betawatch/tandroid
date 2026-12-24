// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bwf extends xuf implements Runnable {
    public final Runnable n;

    public bwf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // xuf
    public final String a() {
        return ho4.x("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (xuf.f.f(this, null, new quf(e))) {
                xuf.g(this);
            }
            throw e;
        }
    }
}
