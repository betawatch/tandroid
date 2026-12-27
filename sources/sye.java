// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vye b;

    public /* synthetic */ sye(vye vyeVar, byte b) {
        this.a = b;
        this.b = vyeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vye vyeVar = this.b;
        switch (b) {
            case 0:
                vyeVar.i();
                break;
            default:
                Runnable runnable = vyeVar.g0;
                vyeVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
