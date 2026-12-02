// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
