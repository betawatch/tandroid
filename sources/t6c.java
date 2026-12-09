// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7c b;
    public final /* synthetic */ long c;

    public /* synthetic */ t6c(f7c f7cVar, long j, byte b) {
        this.a = b;
        this.b = f7cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                f7cVar.c.put(j, 0);
                f7cVar.getNotificationCenter().k(dv7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                f7cVar.n(0, j, false);
                break;
        }
    }
}
