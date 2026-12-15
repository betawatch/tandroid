// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fsf extends brf implements Runnable {
    public final Runnable n;

    public fsf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // brf
    public final String a() {
        return go4.x("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (brf.f.f(this, null, new uqf(e))) {
                brf.g(this);
            }
            throw e;
        }
    }
}
