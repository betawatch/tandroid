// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ yjc c;

    public /* synthetic */ e0d(AtomicBoolean atomicBoolean, yjc yjcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = yjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, yjcVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, yjcVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, yjcVar);
                break;
        }
    }
}
