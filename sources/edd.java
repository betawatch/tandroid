// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class edd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ rvc c;

    public /* synthetic */ edd(WalletEngine2 walletEngine2, rvc rvcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = rvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(rvcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(rvcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(rvcVar);
                break;
        }
    }
}
