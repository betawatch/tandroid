// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hq9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ bf5 b;

    public hq9(ExecutorService executorService, bf5 bf5Var) {
        this.a = executorService;
        this.b = bf5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
