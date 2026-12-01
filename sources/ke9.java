// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ke9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ b95 b;

    public ke9(ExecutorService executorService, b95 b95Var) {
        this.a = executorService;
        this.b = b95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
