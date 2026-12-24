// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ vpc c;

    public /* synthetic */ c6d(WalletEngine2 walletEngine2, vpc vpcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(vpcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(vpcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(vpcVar);
                break;
        }
    }
}
