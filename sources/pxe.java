// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ xfe c;

    public /* synthetic */ pxe(AtomicBoolean atomicBoolean, xfe xfeVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = xfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfe xfeVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, xfeVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, xfeVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, xfeVar);
                break;
        }
    }
}
