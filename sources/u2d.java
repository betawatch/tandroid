// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ smc c;

    public /* synthetic */ u2d(WalletEngine2 walletEngine2, smc smcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = smcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        smc smcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(smcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(smcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(smcVar);
                break;
        }
    }
}
