// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uqf extends qpf implements Runnable {
    public final Runnable n;

    public uqf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // qpf
    public final String a() {
        return bh4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (qpf.f.f(this, null, new jpf(e))) {
                qpf.g(this);
            }
            throw e;
        }
    }
}
