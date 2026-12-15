// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ db5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ qmc f;

    public /* synthetic */ r2d(WalletEngine2 walletEngine2, byte[] bArr, db5 db5Var, String str, qmc qmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = db5Var;
        this.e = str;
        this.f = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.f;
        String str = this.e;
        db5 db5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, db5Var, str, qmcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, db5Var, str, qmcVar);
                break;
        }
    }
}
