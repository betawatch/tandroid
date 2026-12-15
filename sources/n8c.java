// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class n8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8c b;
    public final /* synthetic */ long c;

    public /* synthetic */ n8c(z8c z8cVar, long j, byte b) {
        this.a = b;
        this.b = z8cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                z8cVar.c.put(j, 0);
                z8cVar.getNotificationCenter().k(rv7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                z8cVar.n(0, j, false);
                break;
        }
    }
}
