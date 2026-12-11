// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ ka5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ qkc f;

    public /* synthetic */ p0d(WalletEngine2 walletEngine2, byte[] bArr, ka5 ka5Var, String str, qkc qkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = ka5Var;
        this.e = str;
        this.f = qkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.f;
        String str = this.e;
        ka5 ka5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, ka5Var, str, qkcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, ka5Var, str, qkcVar);
                break;
        }
    }
}
