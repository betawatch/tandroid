// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class fo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ adf b;

    public /* synthetic */ fo8(adf adfVar, byte b) {
        this.a = b;
        this.b = adfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        adf adfVar = this.b;
        switch (b) {
            case 0:
                adfVar.A0();
                break;
            case 1:
                adfVar.p0();
                break;
            default:
                adfVar.onFirstFrameRendered();
                break;
        }
    }
}
