// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b9c b;
    public final /* synthetic */ long c;

    public /* synthetic */ p8c(b9c b9cVar, long j, byte b) {
        this.a = b;
        this.b = b9cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        b9c b9cVar = this.b;
        switch (b) {
            case 0:
                b9cVar.c.put(j, 0);
                b9cVar.getNotificationCenter().k(sv7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                b9cVar.n(0, j, false);
                break;
        }
    }
}
