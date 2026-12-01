// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ lhc c;

    public /* synthetic */ mxc(WalletEngine2 walletEngine2, lhc lhcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = lhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(lhcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(lhcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(lhcVar);
                break;
        }
    }
}
