// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ jic c;

    public /* synthetic */ jyc(WalletEngine2 walletEngine2, jic jicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jic jicVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(jicVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(jicVar);
                break;
            default:
                walletEngine2.lambda$balance$17(jicVar);
                break;
        }
    }
}
