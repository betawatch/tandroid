// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cfb implements dyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ dyc c;
    public final /* synthetic */ kyc d;

    public /* synthetic */ cfb(kyc kycVar, boolean[] zArr, dyc dycVar) {
        this.d = kycVar;
        this.b = zArr;
        this.c = dycVar;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kyc kycVar = this.d;
        dyc dycVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                dycVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                dycVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cfb(boolean[] zArr, dyc dycVar, kyc kycVar) {
        this.b = zArr;
        this.c = dycVar;
        this.d = kycVar;
    }
}
