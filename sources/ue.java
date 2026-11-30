// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ long c;

    public /* synthetic */ ue(gfc gfcVar, long j, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(Long.valueOf(j));
                break;
            default:
                gfcVar.a(Long.valueOf(j));
                break;
        }
    }
}
