// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class psf extends lrf implements Runnable {
    public final Runnable n;

    public psf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // lrf
    public final String a() {
        return io4.x("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (lrf.f.f(this, null, new erf(e))) {
                lrf.g(this);
            }
            throw e;
        }
    }
}
