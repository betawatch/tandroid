// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cnh extends ylh implements Runnable {
    public final Runnable n;

    public cnh(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // ylh
    public final String a() {
        return cz6.n("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ylh.f.f(this, null, new rlh(e))) {
                ylh.g(this);
            }
            throw e;
        }
    }
}
