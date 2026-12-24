// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ kyc c;

    public /* synthetic */ rt3(kyc kycVar, String str) {
        this.c = kycVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                kycVar.a(str);
                break;
            default:
                cn.g3(new bh9(kycVar, lg9.c(str, cn.M(240.0f), tb4.c, 0.75f, null), (byte) 7));
                break;
        }
    }

    public /* synthetic */ rt3(String str, kyc kycVar) {
        this.b = str;
        this.c = kycVar;
    }
}
