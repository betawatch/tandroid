// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
