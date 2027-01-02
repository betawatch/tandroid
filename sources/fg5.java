// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fg5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public fg5(Looper looper) {
        this.a = (byte) 0;
        this.b = new v99(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((v99) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new fs9(runnable, (byte) 0));
                break;
            default:
                ((v99) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ fg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
