// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rtc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ utc b;

    public /* synthetic */ rtc(utc utcVar, byte b) {
        this.a = b;
        this.b = utcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        utc utcVar = this.b;
        switch (b) {
            case 0:
                utcVar.performClick();
                break;
            default:
                utcVar.h.invalidate();
                utcVar.n.invalidate();
                utcVar.e.invalidate();
                break;
        }
    }
}
