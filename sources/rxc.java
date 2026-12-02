// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
