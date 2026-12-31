// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class k1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ rjf c;

    public /* synthetic */ k1g(AtomicBoolean atomicBoolean, rjf rjfVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = rjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, rjfVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, rjfVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, rjfVar);
                break;
        }
    }
}
