// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c1d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ glc c;
    public final /* synthetic */ String d;

    public /* synthetic */ c1d(WalletEngine2 walletEngine2, glc glcVar, String str) {
        this.b = walletEngine2;
        this.c = glcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        glc glcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, glcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(glcVar, str);
                break;
        }
    }

    public /* synthetic */ c1d(WalletEngine2 walletEngine2, String str, glc glcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = glcVar;
    }
}
