// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ jv2(Runnable runnable, byte b) {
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
                bm.r(runnable);
                bm.f3(runnable);
                break;
            case 5:
                bm.r(runnable);
                bm.f3(runnable);
                break;
            default:
                bm.r(runnable);
                bm.f3(runnable);
                break;
        }
    }
}
