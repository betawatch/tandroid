// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2c b;
    public final /* synthetic */ long c;

    public /* synthetic */ d2c(p2c p2cVar, long j, byte b) {
        this.a = b;
        this.b = p2cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p2c p2cVar = this.b;
        switch (b) {
            case 0:
                p2cVar.c.put(j, 0);
                p2cVar.getNotificationCenter().k(lq7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                p2cVar.n(0, j, false);
                break;
        }
    }
}
