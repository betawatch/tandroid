// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ x75 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ lhc f;

    public /* synthetic */ lxc(WalletEngine2 walletEngine2, byte[] bArr, x75 x75Var, String str, lhc lhcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = x75Var;
        this.e = str;
        this.f = lhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.f;
        String str = this.e;
        x75 x75Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, x75Var, str, lhcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, x75Var, str, lhcVar);
                break;
        }
    }
}
