// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ti9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ j95 b;

    public ti9(ExecutorService executorService, j95 j95Var) {
        this.a = executorService;
        this.b = j95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
