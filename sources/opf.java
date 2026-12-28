// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class opf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ d8f c;
    public final /* synthetic */ String d;

    public /* synthetic */ opf(WalletEngine2 walletEngine2, d8f d8fVar, String str) {
        this.b = walletEngine2;
        this.c = d8fVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        d8f d8fVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, d8fVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(d8fVar, str);
                break;
        }
    }

    public /* synthetic */ opf(WalletEngine2 walletEngine2, String str, d8f d8fVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = d8fVar;
    }
}
