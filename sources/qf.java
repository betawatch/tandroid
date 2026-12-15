// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(xmc xmcVar, long j, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(Long.valueOf(j));
                break;
            default:
                xmcVar.a(Long.valueOf(j));
                break;
        }
    }
}
