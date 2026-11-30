// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ez b;

    public /* synthetic */ uy(ez ezVar, byte b) {
        this.a = b;
        this.b = ezVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ez ezVar = this.b;
        switch (b) {
            case 0:
                ezVar.onBackPressed();
                break;
            default:
                ezVar.b1();
                break;
        }
    }
}
