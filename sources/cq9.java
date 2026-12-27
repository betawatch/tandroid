// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cq9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ we5 b;

    public cq9(ExecutorService executorService, we5 we5Var) {
        this.a = executorService;
        this.b = we5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
