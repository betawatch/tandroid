// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class b1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qjf c;

    public /* synthetic */ b1g(WalletEngine2 walletEngine2, qjf qjfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qjf qjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(qjfVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(qjfVar);
                break;
            default:
                walletEngine2.lambda$balance$17(qjfVar);
                break;
        }
    }
}
