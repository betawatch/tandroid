// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfb b;
    public final /* synthetic */ long c;

    public /* synthetic */ qfb(rfb rfbVar, long j, byte b) {
        this.a = b;
        this.b = rfbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.q.c0(rfbVar.b, rfbVar.c, this.c, true, true, rfbVar.n);
                break;
            default:
                rfbVar.q.c0(rfbVar.b, rfbVar.c, this.c, true, true, rfbVar.n);
                break;
        }
    }
}
