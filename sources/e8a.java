// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class e8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m8a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ e8a(m8a m8aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = m8aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        m8a m8aVar = this.b;
        switch (b) {
            case 0:
                if (!m8aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!m8aVar.h) {
                    m8aVar.h = true;
                    m8aVar.e.C();
                    m8aVar.b.removeCallbacks(m8aVar.n);
                    sd4 sd4Var = m8aVar.f;
                    if (sd4Var != null) {
                        sd4Var.h1();
                        m8aVar.f = null;
                    }
                    m8aVar.g = null;
                    m8aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
