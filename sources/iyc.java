// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ r85 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ jic f;

    public /* synthetic */ iyc(WalletEngine2 walletEngine2, byte[] bArr, r85 r85Var, String str, jic jicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = r85Var;
        this.e = str;
        this.f = jicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jic jicVar = this.f;
        String str = this.e;
        r85 r85Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, r85Var, str, jicVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, r85Var, str, jicVar);
                break;
        }
    }
}
