// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ foa b;

    public /* synthetic */ cx0(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.a(true);
                break;
            case 1:
                foaVar.a(true);
                break;
            case 2:
                if (!foaVar.I && foaVar.U) {
                    foaVar.c();
                    break;
                }
                break;
            default:
                foaVar.a(true);
                break;
        }
    }
}
