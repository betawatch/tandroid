// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pk7 extends n2 implements Runnable {
    public final Runnable n;

    public pk7(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // o2
    public final String l() {
        return "task=[" + this.n + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Throwable th) {
            n(th);
            throw th;
        }
    }
}
