// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mh5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public mh5(Looper looper) {
        this.a = (byte) 0;
        this.b = new vd9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new jx9(runnable, (byte) 0));
                break;
            default:
                ((vd9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ mh5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
