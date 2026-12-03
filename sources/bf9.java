// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bf9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ v95 b;

    public bf9(ExecutorService executorService, v95 v95Var) {
        this.a = executorService;
        this.b = v95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
