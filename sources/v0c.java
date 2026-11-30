// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class v0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1c b;
    public final /* synthetic */ long c;

    public /* synthetic */ v0c(h1c h1cVar, long j, byte b) {
        this.a = b;
        this.b = h1cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h1c h1cVar = this.b;
        switch (b) {
            case 0:
                h1cVar.c.put(j, 0);
                h1cVar.getNotificationCenter().k(ep7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                h1cVar.n(0, j, false);
                break;
        }
    }
}
