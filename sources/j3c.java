// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3c b;
    public final /* synthetic */ long c;

    public /* synthetic */ j3c(v3c v3cVar, long j, byte b) {
        this.a = b;
        this.b = v3cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        v3c v3cVar = this.b;
        switch (b) {
            case 0:
                v3cVar.c.put(j, 0);
                v3cVar.getNotificationCenter().k(nr7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                v3cVar.n(0, j, false);
                break;
        }
    }
}
