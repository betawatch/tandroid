// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qkc c;

    public /* synthetic */ q0d(WalletEngine2 walletEngine2, qkc qkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(qkcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(qkcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(qkcVar);
                break;
        }
    }
}
