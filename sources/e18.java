// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g18 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ e18(g18 g18Var, Throwable th, byte b) {
        this.a = b;
        this.b = g18Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                g18Var.e = "failed: " + th.getMessage();
                break;
            default:
                g18Var.e = "benchmark failed: " + th.getMessage();
                break;
        }
    }
}
