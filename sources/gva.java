// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ gva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.b2();
                break;
            case 1:
                kxaVar.onBackPressed();
                break;
            default:
                new ve5(kxaVar.getContext()).show();
                break;
        }
    }
}
