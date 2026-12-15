// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tsf extends prf implements Runnable {
    public final Runnable n;

    public tsf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // prf
    public final String a() {
        return jo4.x("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (prf.f.f(this, null, new irf(e))) {
                prf.g(this);
            }
            throw e;
        }
    }
}
