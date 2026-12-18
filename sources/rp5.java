// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rp5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public rp5(Looper looper) {
        this.a = (byte) 0;
        this.b = new yo9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yo9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new b9a(runnable, (byte) 0));
                break;
            default:
                ((yo9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ rp5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
