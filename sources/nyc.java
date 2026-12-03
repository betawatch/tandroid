// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nyc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qic c;
    public final /* synthetic */ String d;

    public /* synthetic */ nyc(WalletEngine2 walletEngine2, qic qicVar, String str) {
        this.b = walletEngine2;
        this.c = qicVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qic qicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, qicVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(qicVar, str);
                break;
        }
    }

    public /* synthetic */ nyc(WalletEngine2 walletEngine2, String str, qic qicVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = qicVar;
    }
}
