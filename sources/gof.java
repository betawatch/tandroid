// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gof extends cnf implements Runnable {
    public final Runnable n;

    public gof(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // cnf
    public final String a() {
        return en4.x("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (cnf.f.f(this, null, new vmf(e))) {
                cnf.g(this);
            }
            throw e;
        }
    }
}
