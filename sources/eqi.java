// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eqi extends api implements Runnable {
    public final Runnable n;

    public eqi(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // api
    public final String a() {
        return zo6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (api.f.f(this, null, new toi(e))) {
                api.g(this);
            }
            throw e;
        }
    }
}
