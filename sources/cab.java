// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cab implements uwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ cab(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // uwc
    public final Object run() {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                return ndbVar.j();
            default:
                if (ndbVar.L) {
                    return null;
                }
                return ndbVar.U0();
        }
    }
}
