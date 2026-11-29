// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lvc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ rfc c;
    public final /* synthetic */ String d;

    public /* synthetic */ lvc(WalletEngine2 walletEngine2, rfc rfcVar, String str) {
        this.b = walletEngine2;
        this.c = rfcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        rfc rfcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, rfcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(rfcVar, str);
                break;
        }
    }

    public /* synthetic */ lvc(WalletEngine2 walletEngine2, String str, rfc rfcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = rfcVar;
    }
}
