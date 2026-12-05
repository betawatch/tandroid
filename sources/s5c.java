// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class s5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e6c b;
    public final /* synthetic */ long c;

    public /* synthetic */ s5c(e6c e6cVar, long j, byte b) {
        this.a = b;
        this.b = e6cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        e6c e6cVar = this.b;
        switch (b) {
            case 0:
                e6cVar.c.put(j, 0);
                e6cVar.getNotificationCenter().k(rt7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                e6cVar.n(0, j, false);
                break;
        }
    }
}
