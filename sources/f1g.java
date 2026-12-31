// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class f1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ rjf c;

    public /* synthetic */ f1g(WalletEngine2 walletEngine2, rjf rjfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = rjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(rjfVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(rjfVar);
                break;
            default:
                walletEngine2.lambda$balance$17(rjfVar);
                break;
        }
    }
}
