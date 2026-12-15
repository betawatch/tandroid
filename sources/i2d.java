// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ bb5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ jmc f;

    public /* synthetic */ i2d(WalletEngine2 walletEngine2, byte[] bArr, bb5 bb5Var, String str, jmc jmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = bb5Var;
        this.e = str;
        this.f = jmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.f;
        String str = this.e;
        bb5 bb5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, bb5Var, str, jmcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, bb5Var, str, jmcVar);
                break;
        }
    }
}
