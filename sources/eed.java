// default package

import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class eed implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ vwc c;
    public final /* synthetic */ TLMethod_wallet_sendTransfer d;
    public final /* synthetic */ String e;

    public /* synthetic */ eed(WalletEngine2 walletEngine2, vwc vwcVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vwcVar;
        this.d = tLMethod_wallet_sendTransfer;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = this.d;
        vwc vwcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(vwcVar, tLMethod_wallet_sendTransfer, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(vwcVar, tLMethod_wallet_sendTransfer, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(vwcVar, tLMethod_wallet_sendTransfer, str);
                break;
        }
    }
}
