// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zec b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ e35(zec zecVar, Exception exc, byte b) {
        this.a = b;
        this.b = zecVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                zecVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                zecVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                zecVar.a(null, exc.getMessage());
                break;
            default:
                zecVar.a(null, exc.getMessage());
                break;
        }
    }
}
