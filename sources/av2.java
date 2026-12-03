// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class av2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ av2(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$cancelRequest$9(runnable);
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                OpusDred.lambda$whenReadyForGroupCall$2(runnable);
                break;
            case 4:
                pl.r(runnable);
                pl.e3(runnable);
                break;
            case 5:
                pl.r(runnable);
                pl.e3(runnable);
                break;
            default:
                pl.r(runnable);
                pl.e3(runnable);
                break;
        }
    }
}
