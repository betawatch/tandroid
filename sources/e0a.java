// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class e0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ e0a(l0a l0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = l0aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        l0a l0aVar = this.b;
        switch (b) {
            case 0:
                if (!l0aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!l0aVar.h) {
                    l0aVar.h = true;
                    l0aVar.e.C();
                    l0aVar.b.removeCallbacks(l0aVar.n);
                    o94 o94Var = l0aVar.f;
                    if (o94Var != null) {
                        o94Var.g1();
                        l0aVar.f = null;
                    }
                    l0aVar.g = null;
                    l0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
