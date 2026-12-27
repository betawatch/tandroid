// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class d9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ d9a(l9a l9aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = l9aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                if (!l9aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!l9aVar.h) {
                    l9aVar.h = true;
                    l9aVar.e.C();
                    l9aVar.b.removeCallbacks(l9aVar.n);
                    td4 td4Var = l9aVar.f;
                    if (td4Var != null) {
                        td4Var.h1();
                        l9aVar.f = null;
                    }
                    l9aVar.g = null;
                    l9aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
