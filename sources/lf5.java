// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lf5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public lf5(Looper looper) {
        this.a = (byte) 0;
        this.b = new jb9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jb9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new yu9(runnable, (byte) 0));
                break;
            default:
                ((jb9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ lf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
