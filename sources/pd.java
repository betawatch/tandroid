// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd b;

    public /* synthetic */ pd(qd qdVar, byte b) {
        this.a = b;
        this.b = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        switch (b) {
            case 0:
                qdVar.invalidateSelf();
                break;
            case 1:
            default:
                qdVar.a();
                break;
        }
    }
}
