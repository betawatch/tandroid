// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ag(byte b, kyc kycVar, boolean[] zArr) {
        this.a = b;
        this.b = kycVar;
        this.c = zArr;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                kycVar.a(Boolean.TRUE);
                zArr[0] = true;
                efVar.dismiss();
                break;
        }
    }
}
