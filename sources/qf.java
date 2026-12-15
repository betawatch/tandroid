// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(qmc qmcVar, long j, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(Long.valueOf(j));
                break;
            default:
                qmcVar.a(Long.valueOf(j));
                break;
        }
    }
}
