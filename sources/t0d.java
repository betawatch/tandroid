// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t0d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ xkc c;
    public final /* synthetic */ String d;

    public /* synthetic */ t0d(WalletEngine2 walletEngine2, xkc xkcVar, String str) {
        this.b = walletEngine2;
        this.c = xkcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        xkc xkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, xkcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(xkcVar, str);
                break;
        }
    }

    public /* synthetic */ t0d(WalletEngine2 walletEngine2, String str, xkc xkcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = xkcVar;
    }
}
