// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hi5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public hi5(Looper looper) {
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

    public /* synthetic */ hi5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
