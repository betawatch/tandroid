// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ xfe c;
    public final /* synthetic */ bjd d;
    public final /* synthetic */ String e;

    public /* synthetic */ hxe(WalletEngine2 walletEngine2, xfe xfeVar, bjd bjdVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = xfeVar;
        this.d = bjdVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        bjd bjdVar = this.d;
        xfe xfeVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(xfeVar, bjdVar, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(xfeVar, bjdVar, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(xfeVar, bjdVar, str);
                break;
        }
    }
}
