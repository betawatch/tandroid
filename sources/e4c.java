// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class e4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4c b;
    public final /* synthetic */ long c;

    public /* synthetic */ e4c(q4c q4cVar, long j, byte b) {
        this.a = b;
        this.b = q4cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        q4c q4cVar = this.b;
        switch (b) {
            case 0:
                q4cVar.c.put(j, 0);
                q4cVar.getNotificationCenter().k(es7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                q4cVar.n(0, j, false);
                break;
        }
    }
}
