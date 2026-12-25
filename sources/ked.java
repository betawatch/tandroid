// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ked implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ cxc c;
    public final /* synthetic */ String d;

    public /* synthetic */ ked(WalletEngine2 walletEngine2, cxc cxcVar, String str) {
        this.b = walletEngine2;
        this.c = cxcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cxc cxcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, cxcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(cxcVar, str);
                break;
        }
    }

    public /* synthetic */ ked(WalletEngine2 walletEngine2, String str, cxc cxcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = cxcVar;
    }
}
