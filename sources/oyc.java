// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ iic c;

    public /* synthetic */ oyc(AtomicBoolean atomicBoolean, iic iicVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = iicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iic iicVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, iicVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, iicVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, iicVar);
                break;
        }
    }
}
