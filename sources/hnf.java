// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hnf extends dmf implements Runnable {
    public final Runnable n;

    public hnf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // dmf
    public final String a() {
        return rw6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (dmf.f.f(this, null, new wlf(e))) {
                dmf.g(this);
            }
            throw e;
        }
    }
}
