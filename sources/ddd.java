// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ddd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ vf5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ rvc f;

    public /* synthetic */ ddd(WalletEngine2 walletEngine2, byte[] bArr, vf5 vf5Var, String str, rvc rvcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = vf5Var;
        this.e = str;
        this.f = rvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.f;
        String str = this.e;
        vf5 vf5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, vf5Var, str, rvcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, vf5Var, str, rvcVar);
                break;
        }
    }
}
