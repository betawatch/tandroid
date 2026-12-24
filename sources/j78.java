// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k78 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ j78(k78 k78Var, Throwable th, byte b) {
        this.a = b;
        this.b = k78Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.e = "failed: " + th.getMessage();
                break;
            default:
                k78Var.e = "benchmark failed: " + th.getMessage();
                break;
        }
    }
}
