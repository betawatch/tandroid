// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ctf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ nbf c;
    public final /* synthetic */ bfe d;
    public final /* synthetic */ String e;

    public /* synthetic */ ctf(WalletEngine2 walletEngine2, nbf nbfVar, bfe bfeVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = nbfVar;
        this.d = bfeVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        bfe bfeVar = this.d;
        nbf nbfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(nbfVar, bfeVar, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(nbfVar, bfeVar, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(nbfVar, bfeVar, str);
                break;
        }
    }
}
