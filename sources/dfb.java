// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efb b;

    public /* synthetic */ dfb(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        efb efbVar = this.b;
        switch (b) {
            case 0:
                ffb ffbVar = efbVar.v;
                ffbVar.s = 0;
                ffbVar.requestLayout();
                gfb gfbVar = ffbVar.O;
                gfbVar.L(gfbVar.getWidth(), gfbVar.getHeight());
                gfbVar.requestLayout();
                break;
            case 1:
                ffb ffbVar2 = efbVar.v;
                ffbVar2.s = 0;
                ffbVar2.requestLayout();
                gfb gfbVar2 = ffbVar2.O;
                gfbVar2.L(gfbVar2.getWidth(), gfbVar2.getHeight());
                gfbVar2.requestLayout();
                break;
            case 2:
                efbVar.v.post(new dfb(efbVar, (byte) 3));
                break;
            default:
                efbVar.v.y = true;
                break;
        }
    }
}
