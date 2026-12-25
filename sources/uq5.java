// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uq5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public uq5(Looper looper) {
        this.a = (byte) 0;
        this.b = new rp9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rp9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new p9a(runnable, (byte) 0));
                break;
            default:
                ((rp9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ uq5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
