// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class j0d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ mkc c;
    public final /* synthetic */ String d;

    public /* synthetic */ j0d(WalletEngine2 walletEngine2, mkc mkcVar, String str) {
        this.b = walletEngine2;
        this.c = mkcVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        mkc mkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, mkcVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(mkcVar, str);
                break;
        }
    }

    public /* synthetic */ j0d(WalletEngine2 walletEngine2, String str, mkc mkcVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = mkcVar;
    }
}
