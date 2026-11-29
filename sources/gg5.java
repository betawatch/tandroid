// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gg5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public gg5(Looper looper) {
        this.a = (byte) 0;
        this.b = new tb9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tb9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new iv9(runnable, (byte) 0));
                break;
            default:
                ((tb9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ gg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
