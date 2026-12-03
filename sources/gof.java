// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gof extends cnf implements Runnable {
    public final Runnable n;

    public gof(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // cnf
    public final String a() {
        return ig4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (cnf.f.f(this, null, new vmf(e))) {
                cnf.g(this);
            }
            throw e;
        }
    }
}
