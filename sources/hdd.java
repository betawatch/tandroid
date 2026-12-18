// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hdd implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ yvc c;
    public final /* synthetic */ String d;

    public /* synthetic */ hdd(WalletEngine2 walletEngine2, yvc yvcVar, String str) {
        this.b = walletEngine2;
        this.c = yvcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        yvc yvcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, yvcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(yvcVar, str);
                break;
        }
    }

    public /* synthetic */ hdd(WalletEngine2 walletEngine2, String str, yvc yvcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = yvcVar;
    }
}
