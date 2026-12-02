// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hof extends dnf implements Runnable {
    public final Runnable n;

    public hof(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // dnf
    public final String a() {
        return jg4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (dnf.f.f(this, null, new wmf(e))) {
                dnf.g(this);
            }
            throw e;
        }
    }
}
