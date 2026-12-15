// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m2d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qmc c;
    public final /* synthetic */ String d;

    public /* synthetic */ m2d(WalletEngine2 walletEngine2, qmc qmcVar, String str) {
        this.b = walletEngine2;
        this.c = qmcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qmc qmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, qmcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(qmcVar, str);
                break;
        }
    }

    public /* synthetic */ m2d(WalletEngine2 walletEngine2, String str, qmc qmcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = qmcVar;
    }
}
