// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class k8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ k8a(s8a s8aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = s8aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        s8a s8aVar = this.b;
        switch (b) {
            case 0:
                if (!s8aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!s8aVar.h) {
                    s8aVar.h = true;
                    s8aVar.e.C();
                    s8aVar.b.removeCallbacks(s8aVar.n);
                    yd4 yd4Var = s8aVar.f;
                    if (yd4Var != null) {
                        yd4Var.h1();
                        s8aVar.f = null;
                    }
                    s8aVar.g = null;
                    s8aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
