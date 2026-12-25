// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ged implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ ah5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ vwc f;

    public /* synthetic */ ged(WalletEngine2 walletEngine2, byte[] bArr, ah5 ah5Var, String str, vwc vwcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = ah5Var;
        this.e = str;
        this.f = vwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.f;
        String str = this.e;
        ah5 ah5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, ah5Var, str, vwcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, ah5Var, str, vwcVar);
                break;
        }
    }
}
