// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gnf extends cmf implements Runnable {
    public final Runnable n;

    public gnf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // cmf
    public final String a() {
        return sw6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (cmf.f.f(this, null, new vlf(e))) {
                cmf.g(this);
            }
            throw e;
        }
    }
}
