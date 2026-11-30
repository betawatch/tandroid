// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ z65 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ggc f;

    public /* synthetic */ hwc(WalletEngine2 walletEngine2, byte[] bArr, z65 z65Var, String str, ggc ggcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = z65Var;
        this.e = str;
        this.f = ggcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.f;
        String str = this.e;
        z65 z65Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, z65Var, str, ggcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, z65Var, str, ggcVar);
                break;
        }
    }
}
