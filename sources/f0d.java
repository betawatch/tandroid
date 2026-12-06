// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class f0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ g95 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ fkc f;

    public /* synthetic */ f0d(WalletEngine2 walletEngine2, byte[] bArr, g95 g95Var, String str, fkc fkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = g95Var;
        this.e = str;
        this.f = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.f;
        String str = this.e;
        g95 g95Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, g95Var, str, fkcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, g95Var, str, fkcVar);
                break;
        }
    }
}
