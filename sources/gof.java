// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
