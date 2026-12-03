// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gi5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public gi5(Looper looper) {
        this.a = (byte) 0;
        this.b = new ke9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ke9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new yx9(runnable, (byte) 0));
                break;
            default:
                ((ke9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ gi5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
