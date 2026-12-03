// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ iic c;

    public /* synthetic */ iyc(WalletEngine2 walletEngine2, iic iicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = iicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iic iicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(iicVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(iicVar);
                break;
            default:
                walletEngine2.lambda$balance$17(iicVar);
                break;
        }
    }
}
