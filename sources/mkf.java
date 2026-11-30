// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mkf extends ijf implements Runnable {
    public final Runnable n;

    public mkf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // ijf
    public final String a() {
        return me4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ijf.f.f(this, null, new bjf(e))) {
                ijf.g(this);
            }
            throw e;
        }
    }
}
