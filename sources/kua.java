// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kua implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ kua(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.Y1();
                break;
            case 1:
                otc.K0(kxaVar.a, kxaVar.J0, kxaVar.getContext());
                break;
            default:
                kxaVar.Y1();
                break;
        }
    }
}
