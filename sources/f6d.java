// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f6d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ cqc c;
    public final /* synthetic */ String d;

    public /* synthetic */ f6d(WalletEngine2 walletEngine2, cqc cqcVar, String str) {
        this.b = walletEngine2;
        this.c = cqcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cqc cqcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, cqcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(cqcVar, str);
                break;
        }
    }

    public /* synthetic */ f6d(WalletEngine2 walletEngine2, String str, cqc cqcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = cqcVar;
    }
}
