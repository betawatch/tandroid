// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class a1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ d85 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ qjf f;

    public /* synthetic */ a1g(WalletEngine2 walletEngine2, byte[] bArr, d85 d85Var, String str, qjf qjfVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = d85Var;
        this.e = str;
        this.f = qjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qjf qjfVar = this.f;
        String str = this.e;
        d85 d85Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, d85Var, str, qjfVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, d85Var, str, qjfVar);
                break;
        }
    }
}
