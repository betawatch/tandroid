// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ii5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public ii5(Looper looper) {
        this.a = (byte) 0;
        this.b = new le9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((le9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new zx9(runnable, (byte) 0));
                break;
            default:
                ((le9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ ii5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
