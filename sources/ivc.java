// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ivc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ kfc c;

    public /* synthetic */ ivc(WalletEngine2 walletEngine2, kfc kfcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = kfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(kfcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(kfcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(kfcVar);
                break;
        }
    }
}
