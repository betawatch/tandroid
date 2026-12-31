// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bi5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public bi5(Looper looper) {
        this.a = (byte) 0;
        this.b = new od9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new nw9(runnable, (byte) 0));
                break;
            default:
                ((od9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ bi5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
