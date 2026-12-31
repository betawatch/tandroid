// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class e1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ z95 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ rjf f;

    public /* synthetic */ e1g(WalletEngine2 walletEngine2, byte[] bArr, z95 z95Var, String str, rjf rjfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = z95Var;
        this.e = str;
        this.f = rjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.f;
        String str = this.e;
        z95 z95Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, z95Var, str, rjfVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, z95Var, str, rjfVar);
                break;
        }
    }
}
