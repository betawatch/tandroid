// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ejc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjc b;
    public final /* synthetic */ long c;

    public /* synthetic */ ejc(qjc qjcVar, long j, byte b) {
        this.a = b;
        this.b = qjcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qjc qjcVar = this.b;
        switch (b) {
            case 0:
                qjcVar.c.put(j, 0);
                qjcVar.getNotificationCenter().k(j38.z5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                qjcVar.o(0, j, false);
                break;
        }
    }
}
