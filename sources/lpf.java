// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ w7f c;

    public /* synthetic */ lpf(WalletEngine2 walletEngine2, w7f w7fVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = w7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(w7fVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(w7fVar);
                break;
            default:
                walletEngine2.lambda$balance$17(w7fVar);
                break;
        }
    }
}
