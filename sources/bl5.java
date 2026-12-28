// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bl5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public bl5(Looper looper) {
        this.a = (byte) 0;
        this.b = new gh9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gh9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new s0a(runnable, (byte) 0));
                break;
            default:
                ((gh9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ bl5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
