// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class s0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ gfd c;

    public /* synthetic */ s0b(c3b c3bVar, gfd gfdVar, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = gfdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfd gfdVar = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                gj7.w1(c3bVar.a).f4(gfdVar.updates, false);
                break;
            default:
                gj7.w1(c3bVar.a).f4(gfdVar.updates, false);
                break;
        }
    }
}
