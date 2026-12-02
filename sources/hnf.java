// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
