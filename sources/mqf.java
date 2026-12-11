// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mqf extends ipf implements Runnable {
    public final Runnable n;

    public mqf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // ipf
    public final String a() {
        return ah4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ipf.f.f(this, null, new bpf(e))) {
                ipf.g(this);
            }
            throw e;
        }
    }
}
