// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ak5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public ak5(Looper looper) {
        this.a = (byte) 0;
        this.b = new eh9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eh9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new m0a(runnable, (byte) 0));
                break;
            default:
                ((eh9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ ak5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
