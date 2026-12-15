// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ri9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ h95 b;

    public ri9(ExecutorService executorService, h95 h95Var) {
        this.a = executorService;
        this.b = h95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
