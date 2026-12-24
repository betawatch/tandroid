// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hfb implements kyc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ygb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kyc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ kyc f;

    public /* synthetic */ hfb(ygb ygbVar, int i, kyc kycVar, boolean[] zArr, kyc kycVar2) {
        this.b = ygbVar;
        this.c = i;
        this.d = kycVar;
        this.e = zArr;
        this.f = kycVar2;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        kyc kycVar = this.f;
        boolean[] zArr = this.e;
        kyc kycVar2 = this.d;
        int i = this.c;
        ygb ygbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    ygbVar.P();
                }
                if (kycVar2 != null) {
                    kycVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    ygbVar.P();
                }
                if (kycVar2 != null) {
                    kycVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (kycVar != null) {
                    kycVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hfb(ygb ygbVar, boolean[] zArr, int i, kyc kycVar, kyc kycVar2) {
        this.b = ygbVar;
        this.e = zArr;
        this.c = i;
        this.d = kycVar;
        this.f = kycVar2;
    }
}
