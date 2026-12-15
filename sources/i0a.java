// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ i0a(p0a p0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                if (!p0aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!p0aVar.h) {
                    p0aVar.h = true;
                    p0aVar.e.C();
                    p0aVar.b.removeCallbacks(p0aVar.n);
                    r94 r94Var = p0aVar.f;
                    if (r94Var != null) {
                        r94Var.g1();
                        p0aVar.f = null;
                    }
                    p0aVar.g = null;
                    p0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
