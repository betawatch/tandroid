// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ jic c;

    public /* synthetic */ pyc(AtomicBoolean atomicBoolean, jic jicVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = jicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jic jicVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, jicVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, jicVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, jicVar);
                break;
        }
    }
}
