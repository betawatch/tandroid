// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pq5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public pq5(Looper looper) {
        this.a = (byte) 0;
        this.b = new lq9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lq9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new haa(runnable, (byte) 0));
                break;
            default:
                ((lq9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ pq5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
