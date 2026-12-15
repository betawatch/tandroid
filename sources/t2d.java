// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ eb5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ smc f;

    public /* synthetic */ t2d(WalletEngine2 walletEngine2, byte[] bArr, eb5 eb5Var, String str, smc smcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = eb5Var;
        this.e = str;
        this.f = smcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        smc smcVar = this.f;
        String str = this.e;
        eb5 eb5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, eb5Var, str, smcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, eb5Var, str, smcVar);
                break;
        }
    }
}
