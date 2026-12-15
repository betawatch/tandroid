// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a3d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ cnc c;
    public final /* synthetic */ String d;

    public /* synthetic */ a3d(WalletEngine2 walletEngine2, cnc cncVar, String str) {
        this.b = walletEngine2;
        this.c = cncVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        cnc cncVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, cncVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(cncVar, str);
                break;
        }
    }

    public /* synthetic */ a3d(WalletEngine2 walletEngine2, String str, cnc cncVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = cncVar;
    }
}
