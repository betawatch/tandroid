// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ vpc c;

    public /* synthetic */ h6d(AtomicBoolean atomicBoolean, vpc vpcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = vpcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vpc vpcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, vpcVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, vpcVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, vpcVar);
                break;
        }
    }
}
