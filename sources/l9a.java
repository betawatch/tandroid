// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m9a b;

    public /* synthetic */ l9a(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                m9aVar.dismiss();
                break;
            default:
                m9aVar.b();
                break;
        }
    }
}
