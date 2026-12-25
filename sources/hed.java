// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hed implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ vwc c;

    public /* synthetic */ hed(WalletEngine2 walletEngine2, vwc vwcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(vwcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(vwcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(vwcVar);
                break;
        }
    }
}
