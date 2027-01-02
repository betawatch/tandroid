// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ qjf c;

    public /* synthetic */ g1g(AtomicBoolean atomicBoolean, qjf qjfVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = qjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qjf qjfVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, qjfVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, qjfVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, qjfVar);
                break;
        }
    }
}
