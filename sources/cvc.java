// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cvc implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ gfc c;
    public final /* synthetic */ String d;

    public /* synthetic */ cvc(WalletEngine2 walletEngine2, gfc gfcVar, String str) {
        this.b = walletEngine2;
        this.c = gfcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        gfc gfcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, gfcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(gfcVar, str);
                break;
        }
    }

    public /* synthetic */ cvc(WalletEngine2 walletEngine2, String str, gfc gfcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = gfcVar;
    }
}
