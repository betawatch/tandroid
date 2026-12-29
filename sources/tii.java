// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tii extends phi implements Runnable {
    public final Runnable n;

    public tii(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // phi
    public final String a() {
        return zt6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (phi.f.f(this, null, new ihi(e))) {
                phi.g(this);
            }
            throw e;
        }
    }
}
