// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class h0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o0a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ h0a(o0a o0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = o0aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        o0a o0aVar = this.b;
        switch (b) {
            case 0:
                if (!o0aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!o0aVar.h) {
                    o0aVar.h = true;
                    o0aVar.e.C();
                    o0aVar.b.removeCallbacks(o0aVar.n);
                    q94 q94Var = o0aVar.f;
                    if (q94Var != null) {
                        q94Var.g1();
                        o0aVar.f = null;
                    }
                    o0aVar.g = null;
                    o0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
