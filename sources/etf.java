// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class etf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ tc5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ nbf f;

    public /* synthetic */ etf(WalletEngine2 walletEngine2, byte[] bArr, tc5 tc5Var, String str, nbf nbfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = tc5Var;
        this.e = str;
        this.f = nbfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nbf nbfVar = this.f;
        String str = this.e;
        tc5 tc5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, tc5Var, str, nbfVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, tc5Var, str, nbfVar);
                break;
        }
    }
}
