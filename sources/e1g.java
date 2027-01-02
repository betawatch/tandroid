// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e1g implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ xjf c;
    public final /* synthetic */ String d;

    public /* synthetic */ e1g(WalletEngine2 walletEngine2, xjf xjfVar, String str) {
        this.b = walletEngine2;
        this.c = xjfVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        xjf xjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, xjfVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(xjfVar, str);
                break;
        }
    }

    public /* synthetic */ e1g(WalletEngine2 walletEngine2, String str, xjf xjfVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = xjfVar;
    }
}
