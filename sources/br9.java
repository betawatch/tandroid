// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class br9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ ye5 b;

    public br9(ExecutorService executorService, ye5 ye5Var) {
        this.a = executorService;
        this.b = ye5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
