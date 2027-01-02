// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ai7 extends n2 implements Runnable {
    public final Runnable n;

    public ai7(Runnable runnable) {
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
