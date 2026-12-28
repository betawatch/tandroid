// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ rc5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ w7f f;

    public /* synthetic */ kpf(WalletEngine2 walletEngine2, byte[] bArr, rc5 rc5Var, String str, w7f w7fVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = rc5Var;
        this.e = str;
        this.f = w7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.f;
        String str = this.e;
        rc5 rc5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, rc5Var, str, w7fVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, rc5Var, str, w7fVar);
                break;
        }
    }
}
