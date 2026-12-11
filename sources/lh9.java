// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lh9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ pb5 b;

    public lh9(ExecutorService executorService, pb5 pb5Var) {
        this.a = executorService;
        this.b = pb5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
