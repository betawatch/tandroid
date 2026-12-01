// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nh5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public nh5(Looper looper) {
        this.a = (byte) 0;
        this.b = new ud9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ud9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new ix9(runnable, (byte) 0));
                break;
            default:
                ((ud9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ nh5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
