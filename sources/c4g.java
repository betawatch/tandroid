// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c4g extends y2g implements Runnable {
    public final Runnable n;

    public c4g(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // y2g
    public final String a() {
        return jz6.n("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (y2g.f.f(this, null, new r2g(e))) {
                y2g.g(this);
            }
            throw e;
        }
    }
}
