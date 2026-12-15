// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class k0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r0a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ k0a(r0a r0aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = r0aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        r0a r0aVar = this.b;
        switch (b) {
            case 0:
                if (!r0aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!r0aVar.h) {
                    r0aVar.h = true;
                    r0aVar.e.C();
                    r0aVar.b.removeCallbacks(r0aVar.n);
                    r94 r94Var = r0aVar.f;
                    if (r94Var != null) {
                        r94Var.g1();
                        r0aVar.f = null;
                    }
                    r0aVar.g = null;
                    r0aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
