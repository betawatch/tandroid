// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nq5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public nq5(Looper looper) {
        this.a = (byte) 0;
        this.b = new mp9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mp9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new i9a(runnable, (byte) 0));
                break;
            default:
                ((mp9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ nq5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
