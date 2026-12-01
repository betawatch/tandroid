// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class toc implements Runnable {
    public final /* synthetic */ dsb a;

    public toc(dsb dsbVar) {
        this.a = dsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
