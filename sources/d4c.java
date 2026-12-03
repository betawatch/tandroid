// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class d4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4c b;
    public final /* synthetic */ long c;

    public /* synthetic */ d4c(p4c p4cVar, long j, byte b) {
        this.a = b;
        this.b = p4cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p4c p4cVar = this.b;
        switch (b) {
            case 0:
                p4cVar.c.put(j, 0);
                p4cVar.getNotificationCenter().k(ds7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                p4cVar.n(0, j, false);
                break;
        }
    }
}
