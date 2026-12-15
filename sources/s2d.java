// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ s2d(WalletEngine2 walletEngine2, qmc qmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(qmcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(qmcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(qmcVar);
                break;
        }
    }
}
