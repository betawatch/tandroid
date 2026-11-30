// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class emf extends alf implements Runnable {
    public final Runnable n;

    public emf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // alf
    public final String a() {
        return uv6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (alf.f.f(this, null, new tkf(e))) {
                alf.g(this);
            }
            throw e;
        }
    }
}
