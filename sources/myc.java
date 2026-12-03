// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class myc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ pic c;
    public final /* synthetic */ String d;

    public /* synthetic */ myc(WalletEngine2 walletEngine2, pic picVar, String str) {
        this.b = walletEngine2;
        this.c = picVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        pic picVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, picVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(picVar, str);
                break;
        }
    }

    public /* synthetic */ myc(WalletEngine2 walletEngine2, String str, pic picVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = picVar;
    }
}
