// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class g8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8c b;
    public final /* synthetic */ long c;

    public /* synthetic */ g8c(s8c s8cVar, long j, byte b) {
        this.a = b;
        this.b = s8cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                s8cVar.c.put(j, 0);
                s8cVar.getNotificationCenter().k(ov7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                s8cVar.n(0, j, false);
                break;
        }
    }
}
