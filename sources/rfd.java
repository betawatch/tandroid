// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rfd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ eh5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ dyc f;

    public /* synthetic */ rfd(WalletEngine2 walletEngine2, byte[] bArr, eh5 eh5Var, String str, dyc dycVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = eh5Var;
        this.e = str;
        this.f = dycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.f;
        String str = this.e;
        eh5 eh5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, eh5Var, str, dycVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, eh5Var, str, dycVar);
                break;
        }
    }
}
