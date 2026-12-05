// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    public /* synthetic */ jyc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new jyc(kycVar, (byte) 1));
                break;
            default:
                kycVar.a();
                break;
        }
    }
}
