// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class i1g implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ yjf c;
    public final /* synthetic */ String d;

    public /* synthetic */ i1g(WalletEngine2 walletEngine2, yjf yjfVar, String str) {
        this.b = walletEngine2;
        this.c = yjfVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        yjf yjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, yjfVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(yjfVar, str);
                break;
        }
    }

    public /* synthetic */ i1g(WalletEngine2 walletEngine2, String str, yjf yjfVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = yjfVar;
    }
}
