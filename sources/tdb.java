// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wdb b;

    public /* synthetic */ tdb(wdb wdbVar, byte b) {
        this.a = b;
        this.b = wdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wdb wdbVar = this.b;
        switch (b) {
            case 0:
                wdbVar.u = false;
                wdbVar.w = true;
                yv7.f(wdbVar.c).k(yv7.G5, wdbVar, Boolean.FALSE);
                break;
            case 1:
                wdbVar.z = false;
                break;
            case 2:
                wdbVar.k.clear();
                wdbVar.d(true);
                break;
            default:
                yv7.f(wdbVar.c).k(yv7.G5, wdbVar);
                break;
        }
    }
}
