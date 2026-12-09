// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uh9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ pb5 b;

    public uh9(ExecutorService executorService, pb5 pb5Var) {
        this.a = executorService;
        this.b = pb5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
