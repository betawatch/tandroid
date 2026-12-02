// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class l3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3c b;
    public final /* synthetic */ long c;

    public /* synthetic */ l3c(x3c x3cVar, long j, byte b) {
        this.a = b;
        this.b = x3cVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        x3c x3cVar = this.b;
        switch (b) {
            case 0:
                x3cVar.c.put(j, 0);
                x3cVar.getNotificationCenter().k(or7.t5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                x3cVar.n(0, j, false);
                break;
        }
    }
}
