// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ r65 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ kfc f;

    public /* synthetic */ hvc(WalletEngine2 walletEngine2, byte[] bArr, r65 r65Var, String str, kfc kfcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = r65Var;
        this.e = str;
        this.f = kfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.f;
        String str = this.e;
        r65 r65Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, r65Var, str, kfcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, r65Var, str, kfcVar);
                break;
        }
    }
}
