// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qi5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public qi5(Looper looper) {
        this.a = (byte) 0;
        this.b = new qf9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qf9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new gz9(runnable, (byte) 0));
                break;
            default:
                ((qf9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ qi5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
