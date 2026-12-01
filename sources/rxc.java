// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rxc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ vhc c;
    public final /* synthetic */ String d;

    public /* synthetic */ rxc(WalletEngine2 walletEngine2, vhc vhcVar, String str) {
        this.b = walletEngine2;
        this.c = vhcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        vhc vhcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, vhcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(vhcVar, str);
                break;
        }
    }

    public /* synthetic */ rxc(WalletEngine2 walletEngine2, String str, vhc vhcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = vhcVar;
    }
}
