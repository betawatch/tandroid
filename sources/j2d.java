// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ jmc c;

    public /* synthetic */ j2d(WalletEngine2 walletEngine2, jmc jmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(jmcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(jmcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(jmcVar);
                break;
        }
    }
}
