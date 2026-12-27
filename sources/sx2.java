// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ sx2(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$cancelRequest$8(runnable);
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
                an.r(runnable);
                an.h3(runnable);
                break;
            case 5:
                an.r(runnable);
                an.h3(runnable);
                break;
            default:
                an.r(runnable);
                an.h3(runnable);
                break;
        }
    }
}
