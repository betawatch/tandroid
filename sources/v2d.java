// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v2d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ xmc c;
    public final /* synthetic */ String d;

    public /* synthetic */ v2d(WalletEngine2 walletEngine2, xmc xmcVar, String str) {
        this.b = walletEngine2;
        this.c = xmcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        xmc xmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, xmcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(xmcVar, str);
                break;
        }
    }

    public /* synthetic */ v2d(WalletEngine2 walletEngine2, String str, xmc xmcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = xmcVar;
    }
}
