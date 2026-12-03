// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hof extends dnf implements Runnable {
    public final Runnable n;

    public hof(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // dnf
    public final String a() {
        return jg4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (dnf.f.f(this, null, new wmf(e))) {
                dnf.g(this);
            }
            throw e;
        }
    }
}
