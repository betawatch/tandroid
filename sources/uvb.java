// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uvb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwb b;

    public /* synthetic */ uvb(bwb bwbVar, byte b) {
        this.a = b;
        this.b = bwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bwb bwbVar = this.b;
        switch (b) {
            case 0:
                bwbVar.b(false);
                break;
            case 1:
                bwbVar.c();
                break;
            default:
                bwbVar.b(false);
                break;
        }
    }
}
