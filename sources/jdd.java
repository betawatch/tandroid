// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jdd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ rvc c;

    public /* synthetic */ jdd(AtomicBoolean atomicBoolean, rvc rvcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = rvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rvc rvcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, rvcVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, rvcVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, rvcVar);
                break;
        }
    }
}
