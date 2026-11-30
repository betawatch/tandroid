// default package

import java.util.concurrent.ExecutorService;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ mt2(Runnable runnable, byte b) {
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
                ExecutorService executorService = DictationLid.a;
                DictationAsr.Q();
                runnable.run();
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                OpusDred.lambda$whenReadyForGroupCall$2(runnable);
                break;
            case 5:
                gl.r(runnable);
                gl.d3(runnable);
                break;
            case 6:
                gl.r(runnable);
                gl.d3(runnable);
                break;
            default:
                gl.r(runnable);
                gl.d3(runnable);
                break;
        }
    }
}
