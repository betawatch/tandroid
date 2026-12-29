// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class itf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ ubf c;
    public final /* synthetic */ String d;

    public /* synthetic */ itf(WalletEngine2 walletEngine2, ubf ubfVar, String str) {
        this.b = walletEngine2;
        this.c = ubfVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ubf ubfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, ubfVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(ubfVar, str);
                break;
        }
    }

    public /* synthetic */ itf(WalletEngine2 walletEngine2, String str, ubf ubfVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = ubfVar;
    }
}
