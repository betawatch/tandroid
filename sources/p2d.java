// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t2d b;

    public /* synthetic */ p2d(t2d t2dVar, byte b) {
        this.a = b;
        this.b = t2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t2d t2dVar = this.b;
        switch (b) {
            case 0:
                t2dVar.i();
                break;
            default:
                Runnable runnable = t2dVar.d0;
                t2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
