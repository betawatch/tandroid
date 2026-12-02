// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ w75 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ohc f;

    public /* synthetic */ mxc(WalletEngine2 walletEngine2, byte[] bArr, w75 w75Var, String str, ohc ohcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = w75Var;
        this.e = str;
        this.f = ohcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohc ohcVar = this.f;
        String str = this.e;
        w75 w75Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, w75Var, str, ohcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, w75Var, str, ohcVar);
                break;
        }
    }
}
