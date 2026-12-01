// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qxc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ shc c;
    public final /* synthetic */ String d;

    public /* synthetic */ qxc(WalletEngine2 walletEngine2, shc shcVar, String str) {
        this.b = walletEngine2;
        this.c = shcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        shc shcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, shcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(shcVar, str);
                break;
        }
    }

    public /* synthetic */ qxc(WalletEngine2 walletEngine2, String str, shc shcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = shcVar;
    }
}
