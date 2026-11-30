// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r8b b;

    public /* synthetic */ p8b(r8b r8bVar, byte b) {
        this.a = b;
        this.b = r8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r8b r8bVar = this.b;
        switch (b) {
            case 0:
                r8bVar.e();
                break;
            default:
                r8bVar.b();
                break;
        }
    }
}
