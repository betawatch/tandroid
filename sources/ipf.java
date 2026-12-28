// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ipf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ w7f c;
    public final /* synthetic */ fce d;
    public final /* synthetic */ String e;

    public /* synthetic */ ipf(WalletEngine2 walletEngine2, w7f w7fVar, fce fceVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = w7fVar;
        this.d = fceVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        fce fceVar = this.d;
        w7f w7fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(w7fVar, fceVar, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(w7fVar, fceVar, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(w7fVar, fceVar, str);
                break;
        }
    }
}
