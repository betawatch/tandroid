// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class mab implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ mab(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.X1();
                break;
            case 1:
                ycd.Y0(ndbVar.a, ndbVar.K0, ndbVar.getContext());
                break;
            default:
                ndbVar.X1();
                break;
        }
    }
}
