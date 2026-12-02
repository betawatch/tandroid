// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class le9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ a95 b;

    public le9(ExecutorService executorService, a95 a95Var) {
        this.a = executorService;
        this.b = a95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
