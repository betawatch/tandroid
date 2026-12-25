// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class med implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ vwc c;

    public /* synthetic */ med(AtomicBoolean atomicBoolean, vwc vwcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = vwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, vwcVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, vwcVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, vwcVar);
                break;
        }
    }
}
