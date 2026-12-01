// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
