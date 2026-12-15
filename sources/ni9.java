// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ni9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ e95 b;

    public ni9(ExecutorService executorService, e95 e95Var) {
        this.a = executorService;
        this.b = e95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
