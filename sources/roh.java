// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class roh extends nnh implements Runnable {
    public final Runnable n;

    public roh(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // nnh
    public final String a() {
        return qz6.n("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (nnh.f.f(this, null, new gnh(e))) {
                nnh.g(this);
            }
            throw e;
        }
    }
}
