// default package

import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pfd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ dyc c;
    public final /* synthetic */ TLMethod_wallet_sendTransfer d;
    public final /* synthetic */ String e;

    public /* synthetic */ pfd(WalletEngine2 walletEngine2, dyc dycVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = dycVar;
        this.d = tLMethod_wallet_sendTransfer;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = this.d;
        dyc dycVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(dycVar, tLMethod_wallet_sendTransfer, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(dycVar, tLMethod_wallet_sendTransfer, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(dycVar, tLMethod_wallet_sendTransfer, str);
                break;
        }
    }
}
