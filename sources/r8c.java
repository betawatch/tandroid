// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class r8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d9c b;
    public final /* synthetic */ long c;

    public /* synthetic */ r8c(d9c d9cVar, long j, byte b) {
        this.a = b;
        this.b = d9cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                d9cVar.c.put(j, 0);
                d9cVar.getNotificationCenter().k(uv7.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                d9cVar.n(0, j, false);
                break;
        }
    }
}
