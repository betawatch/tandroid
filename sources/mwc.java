// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mwc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ ngc c;
    public final /* synthetic */ String d;

    public /* synthetic */ mwc(WalletEngine2 walletEngine2, ngc ngcVar, String str) {
        this.b = walletEngine2;
        this.c = ngcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ngc ngcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, ngcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(ngcVar, str);
                break;
        }
    }

    public /* synthetic */ mwc(WalletEngine2 walletEngine2, String str, ngc ngcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = ngcVar;
    }
}
