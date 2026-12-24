// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sfd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ dyc c;

    public /* synthetic */ sfd(WalletEngine2 walletEngine2, dyc dycVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = dycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(dycVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(dycVar);
                break;
            default:
                walletEngine2.lambda$balance$17(dycVar);
                break;
        }
    }
}
