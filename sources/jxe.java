// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ tg5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ xfe f;

    public /* synthetic */ jxe(WalletEngine2 walletEngine2, byte[] bArr, tg5 tg5Var, String str, xfe xfeVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = tg5Var;
        this.e = str;
        this.f = xfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfe xfeVar = this.f;
        String str = this.e;
        tg5 tg5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, tg5Var, str, xfeVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, tg5Var, str, xfeVar);
                break;
        }
    }
}
