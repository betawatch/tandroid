// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pg5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public pg5(Looper looper) {
        this.a = (byte) 0;
        this.b = new qc9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qc9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new gw9(runnable, (byte) 0));
                break;
            default:
                ((qc9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ pg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
