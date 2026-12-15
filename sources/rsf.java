// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rsf extends nrf implements Runnable {
    public final Runnable n;

    public rsf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // nrf
    public final String a() {
        return jo4.x("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (nrf.f.f(this, null, new grf(e))) {
                nrf.g(this);
            }
            throw e;
        }
    }
}
