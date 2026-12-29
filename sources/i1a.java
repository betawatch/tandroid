// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p1a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ i1a(p1a p1aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = p1aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        p1a p1aVar = this.b;
        switch (b) {
            case 0:
                if (!p1aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!p1aVar.h) {
                    p1aVar.h = true;
                    p1aVar.e.C();
                    p1aVar.b.removeCallbacks(p1aVar.n);
                    fa4 fa4Var = p1aVar.f;
                    if (fa4Var != null) {
                        fa4Var.h1();
                        p1aVar.f = null;
                    }
                    p1aVar.g = null;
                    p1aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
