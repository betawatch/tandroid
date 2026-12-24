// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class k9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ k9a(s9a s9aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = s9aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        s9a s9aVar = this.b;
        switch (b) {
            case 0:
                if (!s9aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!s9aVar.h) {
                    s9aVar.h = true;
                    s9aVar.e.C();
                    s9aVar.b.removeCallbacks(s9aVar.n);
                    ae4 ae4Var = s9aVar.f;
                    if (ae4Var != null) {
                        ae4Var.h1();
                        s9aVar.f = null;
                    }
                    s9aVar.g = null;
                    s9aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
