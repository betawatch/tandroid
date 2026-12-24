// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class l5g extends h4g implements Runnable {
    public final Runnable n;

    public l5g(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // h4g
    public final String a() {
        return yz6.m("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (h4g.f.f(this, null, new a4g(e))) {
                h4g.g(this);
            }
            throw e;
        }
    }
}
