// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ ohc c;

    public /* synthetic */ nxc(WalletEngine2 walletEngine2, ohc ohcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = ohcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(ohcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(ohcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(ohcVar);
                break;
        }
    }
}
