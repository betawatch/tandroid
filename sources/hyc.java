// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ q85 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ iic f;

    public /* synthetic */ hyc(WalletEngine2 walletEngine2, byte[] bArr, q85 q85Var, String str, iic iicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = q85Var;
        this.e = str;
        this.f = iicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iic iicVar = this.f;
        String str = this.e;
        q85 q85Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, q85Var, str, iicVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, q85Var, str, iicVar);
                break;
        }
    }
}
