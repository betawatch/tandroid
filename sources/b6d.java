// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ ob5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ vpc f;

    public /* synthetic */ b6d(WalletEngine2 walletEngine2, byte[] bArr, ob5 ob5Var, String str, vpc vpcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = ob5Var;
        this.e = str;
        this.f = vpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.f;
        String str = this.e;
        ob5 ob5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, ob5Var, str, vpcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, ob5Var, str, vpcVar);
                break;
        }
    }
}
