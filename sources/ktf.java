// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ktf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ nbf c;

    public /* synthetic */ ktf(AtomicBoolean atomicBoolean, nbf nbfVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = nbfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nbf nbfVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, nbfVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, nbfVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, nbfVar);
                break;
        }
    }
}
