// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class hte implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tte b;
    public final /* synthetic */ long c;

    public /* synthetic */ hte(tte tteVar, long j, byte b) {
        this.a = b;
        this.b = tteVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                tteVar.c.put(j, 0);
                tteVar.getNotificationCenter().k(yv7.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                tteVar.o(0, j, false);
                break;
        }
    }
}
