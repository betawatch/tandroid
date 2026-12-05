// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gg9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ ea5 b;

    public gg9(ExecutorService executorService, ea5 ea5Var) {
        this.a = executorService;
        this.b = ea5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
