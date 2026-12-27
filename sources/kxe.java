// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ xfe c;

    public /* synthetic */ kxe(WalletEngine2 walletEngine2, xfe xfeVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = xfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfe xfeVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(xfeVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(xfeVar);
                break;
            default:
                walletEngine2.lambda$balance$17(xfeVar);
                break;
        }
    }
}
