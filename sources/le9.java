// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
