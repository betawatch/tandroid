// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
