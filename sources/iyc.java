// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ s85 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ jic f;

    public /* synthetic */ iyc(WalletEngine2 walletEngine2, byte[] bArr, s85 s85Var, String str, jic jicVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = s85Var;
        this.e = str;
        this.f = jicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jic jicVar = this.f;
        String str = this.e;
        s85 s85Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, s85Var, str, jicVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, s85Var, str, jicVar);
                break;
        }
    }
}
