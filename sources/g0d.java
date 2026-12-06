// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class g0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ fkc c;

    public /* synthetic */ g0d(WalletEngine2 walletEngine2, fkc fkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(fkcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(fkcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(fkcVar);
                break;
        }
    }
}
