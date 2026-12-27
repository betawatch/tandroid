// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ jhe c;

    public /* synthetic */ eze(AtomicBoolean atomicBoolean, jhe jheVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = jheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, jheVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, jheVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, jheVar);
                break;
        }
    }
}
