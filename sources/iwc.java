// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ ggc c;

    public /* synthetic */ iwc(WalletEngine2 walletEngine2, ggc ggcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = ggcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(ggcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(ggcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(ggcVar);
                break;
        }
    }
}
