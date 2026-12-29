// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ftf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ nbf c;

    public /* synthetic */ ftf(WalletEngine2 walletEngine2, nbf nbfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = nbfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nbf nbfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(nbfVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(nbfVar);
                break;
            default:
                walletEngine2.lambda$balance$17(nbfVar);
                break;
        }
    }
}
