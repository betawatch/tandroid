// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ w7f c;

    public /* synthetic */ qpf(AtomicBoolean atomicBoolean, w7f w7fVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = w7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w7f w7fVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, w7fVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, w7fVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, w7fVar);
                break;
        }
    }
}
