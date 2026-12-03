// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class af9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ u95 b;

    public af9(ExecutorService executorService, u95 u95Var) {
        this.a = executorService;
        this.b = u95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
