// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fof implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iof b;

    public /* synthetic */ fof(iof iofVar, byte b) {
        this.a = b;
        this.b = iofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iof iofVar = this.b;
        switch (b) {
            case 0:
                iofVar.performClick();
                break;
            default:
                iofVar.h.invalidate();
                iofVar.n.invalidate();
                iofVar.e.invalidate();
                break;
        }
    }
}
