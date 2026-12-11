// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class n6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6c b;
    public final /* synthetic */ long c;

    public /* synthetic */ n6c(z6c z6cVar, long j, byte b) {
        this.a = b;
        this.b = z6cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        z6c z6cVar = this.b;
        switch (b) {
            case 0:
                z6cVar.c.put(j, 0);
                z6cVar.getNotificationCenter().k(ru7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                z6cVar.n(0, j, false);
                break;
        }
    }
}
