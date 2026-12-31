// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ee9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ c85 b;

    public ee9(ExecutorService executorService, c85 c85Var) {
        this.a = executorService;
        this.b = c85Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
