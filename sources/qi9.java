// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qi9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ g95 b;

    public qi9(ExecutorService executorService, g95 g95Var) {
        this.a = executorService;
        this.b = g95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
