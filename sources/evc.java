// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class evc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ zec c;

    public /* synthetic */ evc(AtomicBoolean atomicBoolean, zec zecVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = zecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zec zecVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, zecVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, zecVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, zecVar);
                break;
        }
    }
}
