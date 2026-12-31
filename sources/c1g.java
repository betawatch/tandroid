// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class c1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ rjf c;
    public final /* synthetic */ coe d;
    public final /* synthetic */ String e;

    public /* synthetic */ c1g(WalletEngine2 walletEngine2, rjf rjfVar, coe coeVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = rjfVar;
        this.d = coeVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        coe coeVar = this.d;
        rjf rjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(rjfVar, coeVar, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(rjfVar, coeVar, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(rjfVar, coeVar, str);
                break;
        }
    }
}
