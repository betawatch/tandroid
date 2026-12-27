// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cze implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qhe c;
    public final /* synthetic */ String d;

    public /* synthetic */ cze(WalletEngine2 walletEngine2, qhe qheVar, String str) {
        this.b = walletEngine2;
        this.c = qheVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        qhe qheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, qheVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(qheVar, str);
                break;
        }
    }

    public /* synthetic */ cze(WalletEngine2 walletEngine2, String str, qhe qheVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = qheVar;
    }
}
